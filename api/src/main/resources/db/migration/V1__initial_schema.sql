CREATE TABLE users
(
    id                BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    username          VARCHAR(64) UNIQUE NOT NULL,
    email             TEXT UNIQUE        NOT NULL,
    email_verified_at TIMESTAMPTZ,
    password_hash     TEXT               NOT NULL
);

CREATE TABLE organization
(
    id                BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    organization_name TEXT                      NOT NULL,
    created_by        BIGINT               NOT NULL REFERENCES users (id),
    created_at        TIMESTAMPTZ DEFAULT NOW() NOT NULL
);

CREATE TYPE organization_role AS ENUM (
    'OWNER',
    'ADMIN',
    'MEMBER'
);

CREATE TABLE organization_members
(
    user_id         BIGINT            NOT NULL REFERENCES users (id),
    organization_id BIGINT            NOT NULL REFERENCES organization (id),
    role            organization_role NOT NULL DEFAULT 'MEMBER',
    joined_at       TIMESTAMPTZ       NOT NULL DEFAULT NOW(),
    PRIMARY KEY (user_id, organization_id)
);

CREATE TABLE campaign
(
    id              BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    organization_id BIGINT      NOT NULL REFERENCES organization (id),
    campaign_name   TEXT        NOT NULL,
    description     TEXT,
    created_at      TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    created_by      BIGINT NOT NULL REFERENCES users (id),
    expires_at      TIMESTAMPTZ,
    is_active       BOOLEAN     NOT NULL DEFAULT TRUE,
    CHECK (expires_at > created_at)
);

CREATE TYPE campaign_access_level AS ENUM (
    'READ',
    'WRITE'
);

CREATE TABLE campaign_permissions
(
    user_id       BIGINT                NOT NULL REFERENCES users (id),
    campaign_id   BIGINT                NOT NULL REFERENCES campaign (id),
    access_level  campaign_access_level NOT NULL DEFAULT 'READ',
    authorized_at TIMESTAMPTZ           NOT NULL DEFAULT NOW(),
    authorized_by BIGINT           NOT NULL REFERENCES users (id),
    PRIMARY KEY (user_id, campaign_id)
);

CREATE TABLE redirect
(
    id          VARCHAR(14) NOT NULL PRIMARY KEY,
    title       TEXT        NOT NULL,
    long_url    TEXT        NOT NULL,
    created_at  TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    created_by  BIGINT NOT NULL REFERENCES users (id),
    expires_at  TIMESTAMPTZ,
    is_active   BOOLEAN     NOT NULL DEFAULT TRUE,
    campaign_id BIGINT      NOT NULL REFERENCES campaign (id),
    CHECK (expires_at > created_at)
);

CREATE TABLE visitor
(
    id            BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    first_seen_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    last_seen_at  TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    CHECK (last_seen_at >= first_seen_at)
);

CREATE TABLE visit
(
    id               BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    redirect_id      VARCHAR(14) NOT NULL REFERENCES redirect (id),
    ip               INET        NOT NULL,
    visitor_id       BIGINT      NOT NULL REFERENCES visitor (id),
    visited_at       TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    referrer         TEXT,
    country_code     TEXT,
    region           TEXT,
    city             TEXT,
    device_type      TEXT,
    browser          TEXT,
    operating_system TEXT
);