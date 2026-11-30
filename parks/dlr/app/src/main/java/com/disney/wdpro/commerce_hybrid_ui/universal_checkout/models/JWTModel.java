package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.models;

import com.google.common.base.p;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public class JWTModel implements Serializable {
    private static final long serialVersionUID = -2680941841030155102L;
    private p<Data> data = p.a();

    public class Data implements Serializable {
        private static final long serialVersionUID = -2527340200761770560L;
        private p<Token> token = p.a();
        private p<String> jwt = p.a();

        public Data() {
        }

        public String getJwt() {
            return (String) this.jwt.h();
        }

        public Token getToken() {
            return (Token) this.token.h();
        }
    }

    public class Token implements Serializable {
        private static final long serialVersionUID = 801592674382183241L;
        private int refreshTtl;
        private int ttl;
        private p<String> swid = p.a();
        private p<String> scope = p.a();
        private p<String> authenticator = p.a();
        private p<String> sessionTransferKey = p.a();
        private p<String> accessToken = p.a();
        private p<String> refreshToken = p.a();
        private p<String> highTrustExpiresIn = p.a();
        private p<String> initialGrantInChainTime = p.a();

        public Token() {
        }

        public String getAccessToken() {
            return (String) this.accessToken.h();
        }

        public String getAuthenticator() {
            return (String) this.authenticator.h();
        }

        public String getHighTrustExpiresIn() {
            return (String) this.highTrustExpiresIn.h();
        }

        public String getInitialGrantInChainTime() {
            return (String) this.initialGrantInChainTime.h();
        }

        public String getRefreshToken() {
            return (String) this.refreshToken.h();
        }

        public int getRefreshTtl() {
            return this.refreshTtl;
        }

        public String getScope() {
            return (String) this.scope.h();
        }

        public String getSessionTransferKey() {
            return (String) this.sessionTransferKey.h();
        }

        public String getSwid() {
            return (String) this.swid.h();
        }

        public int getTtl() {
            return this.ttl;
        }
    }

    public Data getData() {
        return (Data) this.data.h();
    }
}
