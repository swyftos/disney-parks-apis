package com.go.disney.disneycruise.athome.manager;

import com.go.disney.disneycruise.athome.model.TokenValidationResponse;

/* JADX INFO: loaded from: classes5.dex */
public interface LoginInterface {
    TokenValidationResponse checkLogin(String token);
}
