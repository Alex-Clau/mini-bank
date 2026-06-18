CREATE TABLE sy_user
(
    id         UUID                        NOT NULL,
    created_at TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    updated_at TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    name       TEXT,
    email      TEXT,
    password   TEXT,
    role       TEXT,
    CONSTRAINT pk_sy_user PRIMARY KEY (id)
);