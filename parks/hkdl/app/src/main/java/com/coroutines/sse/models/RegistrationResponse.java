package com.coroutines.sse.models;

import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0080\b\u0018\u00002\u00020\u0001:\u0001#B)\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003J1\u0010\u0019\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f0\u001eJ\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u001fHÖ\u0001R \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR \u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006$"}, d2 = {"Lcom/inmobile/sse/models/RegistrationResponse;", MMEConstants.EMPTY, "signatureList", MMEConstants.EMPTY, "Lcom/inmobile/sse/models/SignatureList;", "broadcastkey", "Lcom/inmobile/sse/models/RegistrationResponse$BroadcastKey;", "mlResponse", "Lcom/inmobile/sse/models/MobileRiskModelResponse;", "(Ljava/util/List;Lcom/inmobile/sse/models/RegistrationResponse$BroadcastKey;Lcom/inmobile/sse/models/MobileRiskModelResponse;)V", "getBroadcastkey", "()Lcom/inmobile/sse/models/RegistrationResponse$BroadcastKey;", "setBroadcastkey", "(Lcom/inmobile/sse/models/RegistrationResponse$BroadcastKey;)V", "getMlResponse", "()Lcom/inmobile/sse/models/MobileRiskModelResponse;", "setMlResponse", "(Lcom/inmobile/sse/models/MobileRiskModelResponse;)V", "getSignatureList", "()Ljava/util/List;", "setSignatureList", "(Ljava/util/List;)V", "component1", "component2", "component3", "copy", "equals", MMEConstants.EMPTY, "other", "getVersions", MMEConstants.EMPTY, MMEConstants.EMPTY, "hashCode", MMEConstants.EMPTY, "toString", "BroadcastKey", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
@SourceDebugExtension({"SMAP\nRegistrationResponse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RegistrationResponse.kt\ncom/inmobile/sse/models/RegistrationResponse\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,27:1\n1855#2,2:28\n*S KotlinDebug\n*F\n+ 1 RegistrationResponse.kt\ncom/inmobile/sse/models/RegistrationResponse\n*L\n21#1:28,2\n*E\n"})
public final /* data */ class RegistrationResponse {

    /* JADX INFO: renamed from: ѳ04730473047304730473ѳ, reason: contains not printable characters */
    public static int f77104730473047304730473 = 0;

    /* JADX INFO: renamed from: ѳ0473ѳ047304730473ѳ, reason: contains not printable characters */
    public static int f7720473047304730473 = 2;

    /* JADX INFO: renamed from: ѳѳ0473ѳ04730473ѳ, reason: contains not printable characters */
    public static int f773047304730473 = 88;

    /* JADX INFO: renamed from: ѳѳѳ047304730473ѳ, reason: contains not printable characters */
    public static int f774047304730473 = 1;

    @SerializedName("broadcast_key_set")
    private BroadcastKey broadcastkey;

    @SerializedName("mobile_risk_model_response")
    private MobileRiskModelResponse mlResponse;

    @SerializedName("signature_lists")
    private List<SignatureList> signatureList;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012(\b\u0002\u0010\u0004\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0006¢\u0006\u0002\u0010\u0007J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u0011\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0006HÆ\u0003J?\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032(\b\u0002\u0010\u0004\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R:\u0010\u0004\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/inmobile/sse/models/RegistrationResponse$BroadcastKey;", MMEConstants.EMPTY, "type", MMEConstants.EMPTY, "data", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "(Ljava/lang/String;Ljava/util/HashMap;)V", "getData", "()Ljava/util/HashMap;", "setData", "(Ljava/util/HashMap;)V", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", MMEConstants.EMPTY, "other", "hashCode", MMEConstants.EMPTY, "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final /* data */ class BroadcastKey {

        /* JADX INFO: renamed from: ѳ047304730473ѳѳ0473, reason: contains not printable characters */
        public static int f7750473047304730473 = 0;

        /* JADX INFO: renamed from: ѳ0473ѳ0473ѳѳ0473, reason: contains not printable characters */
        public static int f776047304730473 = 2;

        /* JADX INFO: renamed from: ѳѳ0473ѳѳѳ0473, reason: contains not printable characters */
        public static int f77704730473 = 45;

        /* JADX INFO: renamed from: ѳѳѳѳ0473ѳ0473, reason: contains not printable characters */
        public static int f77804730473 = 1;
        private HashMap<String, String> data;
        private String type;

        /* JADX WARN: Multi-variable type inference failed */
        public BroadcastKey() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ BroadcastKey copy$default(BroadcastKey broadcastKey, String str, HashMap map, int i, Object obj) {
            int i2 = f77704730473;
            if ((i2 * (f77804730473 + i2)) % f776047304730473 != 0) {
                f77704730473 = 93;
                f7750473047304730473 = m857047304730473();
                int iM857047304730473 = m857047304730473();
                if ((iM857047304730473 * (f77804730473 + iM857047304730473)) % f776047304730473 != 0) {
                    f77704730473 = 95;
                    f7750473047304730473 = m857047304730473();
                }
            }
            if ((i & 1) != 0) {
                str = broadcastKey.type;
            }
            if ((i & 2) != 0) {
                map = broadcastKey.data;
            }
            return broadcastKey.copy(str, map);
        }

        /* JADX INFO: renamed from: ѳ04730473ѳѳѳ0473, reason: contains not printable characters */
        public static int m855047304730473() {
            return 0;
        }

        /* JADX INFO: renamed from: ѳ0473ѳѳ0473ѳ0473, reason: contains not printable characters */
        public static int m856047304730473() {
            return 2;
        }

        /* JADX INFO: renamed from: ѳѳ04730473ѳѳ0473, reason: contains not printable characters */
        public static int m857047304730473() {
            return 23;
        }

        /* JADX INFO: renamed from: ѳѳѳ0473ѳѳ0473, reason: contains not printable characters */
        public static int m85804730473() {
            return 1;
        }

        public final String component1() {
            int i = f77704730473;
            if (((f77804730473 + i) * i) % m856047304730473() != m855047304730473()) {
                f77704730473 = m857047304730473();
                f7750473047304730473 = m857047304730473();
            }
            String str = this.type;
            int i2 = f77704730473;
            if (((f77804730473 + i2) * i2) % f776047304730473 != m855047304730473()) {
                f77704730473 = m857047304730473();
                f7750473047304730473 = m857047304730473();
            }
            return str;
        }

        public final HashMap<String, String> component2() {
            HashMap<String, String> map = this.data;
            int i = f77704730473;
            if ((i * (f77804730473 + i)) % m856047304730473() != 0) {
                f77704730473 = m857047304730473();
                f7750473047304730473 = 31;
            }
            return map;
        }

        public final BroadcastKey copy(String type, HashMap<String, String> data) {
            BroadcastKey broadcastKey = new BroadcastKey(type, data);
            int i = f77704730473;
            if ((i * (f77804730473 + i)) % f776047304730473 != 0) {
                f77704730473 = 9;
                f7750473047304730473 = m857047304730473();
            }
            return broadcastKey;
        }

        public boolean equals(Object other) {
            int i = f77704730473;
            if ((i * (f77804730473 + i)) % m856047304730473() != 0) {
                f77704730473 = 61;
                f7750473047304730473 = 10;
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof BroadcastKey)) {
                return false;
            }
            BroadcastKey broadcastKey = (BroadcastKey) other;
            if (!Intrinsics.areEqual(this.type, broadcastKey.type)) {
                return false;
            }
            HashMap<String, String> map = this.data;
            int i2 = f77704730473;
            if (((f77804730473 + i2) * i2) % f776047304730473 != f7750473047304730473) {
                f77704730473 = m857047304730473();
                f7750473047304730473 = m857047304730473();
            }
            return Intrinsics.areEqual(map, broadcastKey.data);
        }

        public final HashMap<String, String> getData() {
            if (((f77704730473 + m85804730473()) * f77704730473) % f776047304730473 != f7750473047304730473) {
                f77704730473 = 36;
                f7750473047304730473 = m857047304730473();
            }
            return this.data;
        }

        public final String getType() {
            String str = this.type;
            if (((f77704730473 + m85804730473()) * f77704730473) % f776047304730473 != m855047304730473()) {
                f77704730473 = 47;
                int iM857047304730473 = m857047304730473();
                f776047304730473 = iM857047304730473;
                int i = f77704730473;
                if (((f77804730473 + i) * i) % iM857047304730473 != f7750473047304730473) {
                    f77704730473 = 98;
                    f7750473047304730473 = 42;
                }
            }
            return str;
        }

        public int hashCode() {
            int iHashCode;
            String str = this.type;
            if (str == null) {
                int i = f77704730473;
                int i2 = f77804730473;
                int i3 = f776047304730473;
                if (((i + i2) * i) % i3 != f7750473047304730473) {
                    if ((i * (i2 + i)) % i3 != 0) {
                        f77704730473 = 31;
                        f7750473047304730473 = m857047304730473();
                    }
                    f77704730473 = 91;
                    f7750473047304730473 = 34;
                }
                iHashCode = 0;
            } else {
                iHashCode = str.hashCode();
            }
            int i4 = iHashCode * 31;
            HashMap<String, String> map = this.data;
            return i4 + (map != null ? map.hashCode() : 0);
        }

        public final void setData(HashMap<String, String> map) {
            int i = f77704730473;
            int i2 = f77804730473;
            int i3 = f776047304730473;
            int i4 = ((i + i2) * i) % i3;
            int i5 = f7750473047304730473;
            if (i4 != i5) {
                if (((i2 + i) * i) % i3 != i5) {
                    f77704730473 = 81;
                    f7750473047304730473 = 80;
                }
                f77704730473 = m857047304730473();
                f7750473047304730473 = m857047304730473();
            }
            this.data = map;
        }

        public final void setType(String str) {
            int iM857047304730473 = (m857047304730473() + f77804730473) * m857047304730473();
            int i = f776047304730473;
            int i2 = iM857047304730473 % i;
            int i3 = f7750473047304730473;
            if (i2 != i3) {
                int i4 = f77704730473;
                if (((f77804730473 + i4) * i4) % i != i3) {
                    f77704730473 = 41;
                    f7750473047304730473 = m857047304730473();
                }
                f77704730473 = 17;
                f7750473047304730473 = 12;
            }
            this.type = str;
        }

        public String toString() {
            return "BroadcastKey(type=" + this.type + ", data=" + this.data + ")";
        }

        public BroadcastKey(String str, HashMap<String, String> map) {
            this.type = str;
            this.data = map;
        }

        public /* synthetic */ BroadcastKey(String str, HashMap map, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : map);
        }
    }

    public RegistrationResponse(List<SignatureList> list, BroadcastKey broadcastKey, MobileRiskModelResponse mobileRiskModelResponse) {
        Intrinsics.checkNotNullParameter(list, "signatureList");
        this.signatureList = list;
        this.broadcastkey = broadcastKey;
        this.mlResponse = mobileRiskModelResponse;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RegistrationResponse copy$default(RegistrationResponse registrationResponse, List list, BroadcastKey broadcastKey, MobileRiskModelResponse mobileRiskModelResponse, int i, Object obj) {
        int i2 = f773047304730473;
        if (((f774047304730473 + i2) * i2) % f7720473047304730473 != f77104730473047304730473) {
            f773047304730473 = 1;
            f77104730473047304730473 = m8530473047304730473();
        }
        int i3 = i & 1;
        int i4 = f773047304730473;
        if (((f774047304730473 + i4) * i4) % m8540473() != f77104730473047304730473) {
            f773047304730473 = m8530473047304730473();
            f77104730473047304730473 = m8530473047304730473();
        }
        if (i3 != 0) {
            list = registrationResponse.signatureList;
        }
        if ((i & 2) != 0) {
            broadcastKey = registrationResponse.broadcastkey;
        }
        if ((i & 4) != 0) {
            mobileRiskModelResponse = registrationResponse.mlResponse;
        }
        return registrationResponse.copy(list, broadcastKey, mobileRiskModelResponse);
    }

    /* JADX INFO: renamed from: ѳ04730473ѳ04730473ѳ, reason: contains not printable characters */
    public static int m8510473047304730473() {
        return 0;
    }

    /* JADX INFO: renamed from: ѳ0473ѳѳѳѳ0473, reason: contains not printable characters */
    public static int m85204730473() {
        return 1;
    }

    /* JADX INFO: renamed from: ѳѳ0473047304730473ѳ, reason: contains not printable characters */
    public static int m8530473047304730473() {
        return 30;
    }

    /* JADX INFO: renamed from: ѳѳѳѳѳѳ0473, reason: contains not printable characters */
    public static int m8540473() {
        return 2;
    }

    public final List<SignatureList> component1() {
        int i = f773047304730473;
        if (((f774047304730473 + i) * i) % f7720473047304730473 != f77104730473047304730473) {
            f773047304730473 = 76;
            f77104730473047304730473 = m8530473047304730473();
        }
        return this.signatureList;
    }

    public final BroadcastKey component2() {
        int iM8530473047304730473 = m8530473047304730473() + f774047304730473;
        int iM8530473047304730474 = m8530473047304730473();
        int i = f773047304730473;
        if (((f774047304730473 + i) * i) % f7720473047304730473 != f77104730473047304730473) {
            f773047304730473 = m8530473047304730473();
            f77104730473047304730473 = m8530473047304730473();
        }
        if ((iM8530473047304730473 * iM8530473047304730474) % f7720473047304730473 != f77104730473047304730473) {
            f773047304730473 = 87;
            f77104730473047304730473 = 45;
        }
        return this.broadcastkey;
    }

    public final MobileRiskModelResponse component3() {
        int i = f773047304730473;
        int i2 = f774047304730473;
        int i3 = f7720473047304730473;
        if (((i + i2) * i) % i3 != f77104730473047304730473) {
            if ((i * (i2 + i)) % i3 != 0) {
                f773047304730473 = 98;
                f77104730473047304730473 = m8530473047304730473();
            }
            f773047304730473 = 67;
            f77104730473047304730473 = m8530473047304730473();
        }
        return this.mlResponse;
    }

    public final RegistrationResponse copy(List<SignatureList> signatureList, BroadcastKey broadcastkey, MobileRiskModelResponse mlResponse) {
        int i = f773047304730473;
        if ((i * (f774047304730473 + i)) % m8540473() != 0) {
            f773047304730473 = m8530473047304730473();
            f77104730473047304730473 = 5;
        }
        Intrinsics.checkNotNullParameter(signatureList, "signatureList");
        int i2 = f773047304730473;
        if ((i2 * (f774047304730473 + i2)) % f7720473047304730473 != 0) {
            f773047304730473 = m8530473047304730473();
            f77104730473047304730473 = m8530473047304730473();
        }
        return new RegistrationResponse(signatureList, broadcastkey, mlResponse);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RegistrationResponse)) {
            return false;
        }
        int i = f773047304730473;
        int i2 = f774047304730473;
        int i3 = (i + i2) * i;
        int i4 = f7720473047304730473;
        if (i3 % i4 != f77104730473047304730473) {
            f773047304730473 = 34;
            f77104730473047304730473 = 60;
        }
        RegistrationResponse registrationResponse = (RegistrationResponse) other;
        List<SignatureList> list = this.signatureList;
        int i5 = f773047304730473;
        if ((i5 * (i2 + i5)) % i4 != 0) {
            f773047304730473 = m8530473047304730473();
            f77104730473047304730473 = m8530473047304730473();
        }
        return Intrinsics.areEqual(list, registrationResponse.signatureList) && Intrinsics.areEqual(this.broadcastkey, registrationResponse.broadcastkey) && Intrinsics.areEqual(this.mlResponse, registrationResponse.mlResponse);
    }

    public final BroadcastKey getBroadcastkey() {
        return this.broadcastkey;
    }

    public final MobileRiskModelResponse getMlResponse() {
        int i = f773047304730473;
        if ((i * (f774047304730473 + i)) % f7720473047304730473 != 0) {
            f773047304730473 = m8530473047304730473();
            f77104730473047304730473 = m8530473047304730473();
        }
        int i2 = f773047304730473;
        if (((f774047304730473 + i2) * i2) % f7720473047304730473 != f77104730473047304730473) {
            f773047304730473 = 75;
            f77104730473047304730473 = m8530473047304730473();
        }
        return this.mlResponse;
    }

    public final List<SignatureList> getSignatureList() {
        List<SignatureList> list = this.signatureList;
        int i = f773047304730473;
        if (((f774047304730473 + i) * i) % f7720473047304730473 != m8510473047304730473()) {
            f773047304730473 = 55;
            int iM8530473047304730473 = m8530473047304730473();
            f774047304730473 = iM8530473047304730473;
            int i2 = f773047304730473;
            if ((i2 * (iM8530473047304730473 + i2)) % f7720473047304730473 != 0) {
                f773047304730473 = 93;
                f774047304730473 = m8530473047304730473();
            }
        }
        return list;
    }

    public final Map<String, String> getVersions() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i = f773047304730473;
        if ((i * (f774047304730473 + i)) % m8540473() != 0) {
            f773047304730473 = 98;
            f77104730473047304730473 = m8530473047304730473();
        }
        for (SignatureList signatureList : this.signatureList) {
            linkedHashMap.put(StringsKt.replace$default(signatureList.getData().getType(), "malwareV2", MMEConstants.MALWARE, false, 4, (Object) null), signatureList.getData().getVersion());
            int i2 = f773047304730473;
            if (((f774047304730473 + i2) * i2) % f7720473047304730473 != f77104730473047304730473) {
                f773047304730473 = m8530473047304730473();
                f77104730473047304730473 = 81;
            }
        }
        return linkedHashMap;
    }

    public int hashCode() {
        int iM8530473047304730473 = m8530473047304730473();
        if ((iM8530473047304730473 * (f774047304730473 + iM8530473047304730473)) % f7720473047304730473 != 0) {
            f773047304730473 = 46;
            f77104730473047304730473 = m8530473047304730473();
            int i = f773047304730473;
            if (((f774047304730473 + i) * i) % f7720473047304730473 != m8510473047304730473()) {
                f773047304730473 = m8530473047304730473();
                f77104730473047304730473 = m8530473047304730473();
            }
        }
        int iHashCode = this.signatureList.hashCode() * 31;
        BroadcastKey broadcastKey = this.broadcastkey;
        int iHashCode2 = (iHashCode + (broadcastKey == null ? 0 : broadcastKey.hashCode())) * 31;
        MobileRiskModelResponse mobileRiskModelResponse = this.mlResponse;
        return iHashCode2 + (mobileRiskModelResponse != null ? mobileRiskModelResponse.hashCode() : 0);
    }

    public final void setBroadcastkey(BroadcastKey broadcastKey) {
        this.broadcastkey = broadcastKey;
    }

    public final void setMlResponse(MobileRiskModelResponse mobileRiskModelResponse) {
        if (((m8530473047304730473() + f774047304730473) * m8530473047304730473()) % f7720473047304730473 != f77104730473047304730473) {
            int iM8530473047304730473 = m8530473047304730473();
            if ((iM8530473047304730473 * (f774047304730473 + iM8530473047304730473)) % m8540473() != 0) {
                f773047304730473 = 13;
                f77104730473047304730473 = m8530473047304730473();
            }
            f773047304730473 = 98;
            f77104730473047304730473 = 1;
        }
        this.mlResponse = mobileRiskModelResponse;
    }

    public final void setSignatureList(List<SignatureList> list) {
        int iM8530473047304730473 = m8530473047304730473();
        if ((iM8530473047304730473 * (f774047304730473 + iM8530473047304730473)) % f7720473047304730473 != 0) {
            f773047304730473 = m8530473047304730473();
            int iM8530473047304730474 = m8530473047304730473();
            f774047304730473 = iM8530473047304730474;
            int i = f773047304730473;
            if ((i * (iM8530473047304730474 + i)) % f7720473047304730473 != 0) {
                f773047304730473 = m8530473047304730473();
                f774047304730473 = m8530473047304730473();
            }
        }
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.signatureList = list;
    }

    public String toString() {
        if (((f773047304730473 + m85204730473()) * f773047304730473) % f7720473047304730473 != m8510473047304730473()) {
            f773047304730473 = 69;
            f77104730473047304730473 = 63;
        }
        return "RegistrationResponse(signatureList=" + this.signatureList + ", broadcastkey=" + this.broadcastkey + ", mlResponse=" + this.mlResponse + ")";
    }

    public /* synthetic */ RegistrationResponse(List list, BroadcastKey broadcastKey, MobileRiskModelResponse mobileRiskModelResponse, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i & 2) != 0 ? null : broadcastKey, mobileRiskModelResponse);
    }
}
