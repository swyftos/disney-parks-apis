package org.jose4j.jwt.consumer;

import java.util.List;
import org.jose4j.jwt.JwtClaims;
import org.jose4j.jwx.JsonWebStructure;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class JwtContext {
    private List<JsonWebStructure> joseObjects;
    private String jwt;
    private JwtClaims jwtClaims;

    public JwtContext(String str, JwtClaims jwtClaims, List<JsonWebStructure> list) {
        this.jwt = str;
        this.jwtClaims = jwtClaims;
        this.joseObjects = list;
    }

    public JwtClaims getJwtClaims() {
        return this.jwtClaims;
    }

    void setJwtClaims(JwtClaims jwtClaims) {
        this.jwtClaims = jwtClaims;
    }

    public List<JsonWebStructure> getJoseObjects() {
        return this.joseObjects;
    }

    public String getJwt() {
        return this.jwt;
    }
}
