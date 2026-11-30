package com.coroutines.sse.models.appobjects;

import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import com.coroutines.sse.models.IApplicationObject;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0080\b\u0018\u0000 \u00162\u00020\u0001:\u0002\u0016\u0017B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/inmobile/sse/models/appobjects/AFATokenApplicationObject;", "Lcom/inmobile/sse/models/IApplicationObject;", "data", "Lcom/inmobile/sse/models/appobjects/AFATokenApplicationObject$Data;", "(Lcom/inmobile/sse/models/appobjects/AFATokenApplicationObject$Data;)V", "getData", "()Lcom/inmobile/sse/models/appobjects/AFATokenApplicationObject$Data;", "type", MMEConstants.EMPTY, "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "component1", "copy", "equals", MMEConstants.EMPTY, "other", MMEConstants.EMPTY, "hashCode", MMEConstants.EMPTY, "toString", "Companion", "Data", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
public final /* data */ class AFATokenApplicationObject implements IApplicationObject {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;

    /* JADX INFO: renamed from: Ѱ04700470Ѱ0470Ѱ0470, reason: contains not printable characters */
    public static int f8750470047004700470 = 1;

    /* JADX INFO: renamed from: Ѱ0470Ѱ04700470Ѱ0470, reason: contains not printable characters */
    public static int f8760470047004700470 = 2;

    /* JADX INFO: renamed from: Ѱ0470ѰѰ0470Ѱ0470, reason: contains not printable characters */
    public static int f877047004700470 = 68;

    /* JADX INFO: renamed from: ѰѰ0470Ѱ0470Ѱ0470, reason: contains not printable characters */
    public static int f878047004700470;
    private final Data data;
    private String type;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/inmobile/sse/models/appobjects/AFATokenApplicationObject$Companion;", MMEConstants.EMPTY, "()V", "create", "Lcom/inmobile/sse/models/appobjects/AFATokenApplicationObject;", "afaToken", MMEConstants.EMPTY, "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: Ѱ04700470ѰѰ04700470, reason: contains not printable characters */
        public static int f8790470047004700470 = 2;

        /* JADX INFO: renamed from: Ѱ0470Ѱ0470Ѱ04700470, reason: contains not printable characters */
        public static int f8800470047004700470 = 0;

        /* JADX INFO: renamed from: Ѱ0470ѰѰѰ04700470, reason: contains not printable characters */
        public static int f881047004700470 = 7;

        /* JADX INFO: renamed from: ѰѰ04700470Ѱ04700470, reason: contains not printable characters */
        public static int f8820470047004700470 = 1;

        private Companion() {
        }

        /* JADX INFO: renamed from: ѰѰ0470ѰѰ04700470, reason: contains not printable characters */
        public static int m953047004700470() {
            return 1;
        }

        /* JADX INFO: renamed from: ѰѰѰ0470Ѱ04700470, reason: contains not printable characters */
        public static int m954047004700470() {
            return 52;
        }

        public final AFATokenApplicationObject create(String afaToken) {
            Intrinsics.checkNotNullParameter(afaToken, "afaToken");
            int i = f881047004700470;
            if (((f8820470047004700470 + i) * i) % f8790470047004700470 != f8800470047004700470) {
                f881047004700470 = 93;
                f8800470047004700470 = 43;
            }
            int i2 = f881047004700470;
            if ((i2 * (m953047004700470() + i2)) % f8790470047004700470 != 0) {
                f881047004700470 = 90;
                f8790470047004700470 = m954047004700470();
            }
            return new AFATokenApplicationObject(new Data(afaToken));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/inmobile/sse/models/appobjects/AFATokenApplicationObject$Data;", MMEConstants.EMPTY, "afaToken", MMEConstants.EMPTY, "(Ljava/lang/String;)V", "getAfaToken", "()Ljava/lang/String;", "component1", "copy", "equals", MMEConstants.EMPTY, "other", "hashCode", MMEConstants.EMPTY, "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final /* data */ class Data {

        /* JADX INFO: renamed from: Ѱ047004700470Ѱ04700470, reason: contains not printable characters */
        public static int f88304700470047004700470 = 28;

        /* JADX INFO: renamed from: Ѱ0470ѰѰ047004700470, reason: contains not printable characters */
        public static int f8840470047004700470 = 2;

        /* JADX INFO: renamed from: ѰѰ0470Ѱ047004700470, reason: contains not printable characters */
        public static int f8850470047004700470 = 0;

        /* JADX INFO: renamed from: ѰѰѰѰ047004700470, reason: contains not printable characters */
        public static int f886047004700470 = 1;

        @SerializedName("afa_token")
        private final String afaToken;

        public Data(String str) {
            Intrinsics.checkNotNullParameter(str, "afaToken");
            this.afaToken = str;
        }

        public static /* synthetic */ Data copy$default(Data data, String str, int i, Object obj) {
            int iM9570470047004700470 = m9570470047004700470();
            if ((iM9570470047004700470 * (f886047004700470 + iM9570470047004700470)) % f8840470047004700470 != 0) {
                int i2 = f88304700470047004700470;
                if ((i2 * (m95604700470047004700470() + i2)) % f8840470047004700470 != 0) {
                    f88304700470047004700470 = 36;
                    f8850470047004700470 = m9570470047004700470();
                }
                f88304700470047004700470 = m9570470047004700470();
                f8850470047004700470 = m9570470047004700470();
            }
            if ((i & 1) != 0) {
                str = data.afaToken;
            }
            return data.copy(str);
        }

        /* JADX INFO: renamed from: Ѱ04700470Ѱ047004700470, reason: contains not printable characters */
        public static int m95504700470047004700470() {
            return 2;
        }

        /* JADX INFO: renamed from: Ѱ0470Ѱ0470047004700470, reason: contains not printable characters */
        public static int m95604700470047004700470() {
            return 1;
        }

        /* JADX INFO: renamed from: ѰѰѰ0470047004700470, reason: contains not printable characters */
        public static int m9570470047004700470() {
            return 5;
        }

        public final String component1() {
            int i = f88304700470047004700470;
            if ((i * (f886047004700470 + i)) % m95504700470047004700470() != 0) {
                f88304700470047004700470 = 39;
                f8850470047004700470 = 53;
            }
            String str = this.afaToken;
            int i2 = f88304700470047004700470;
            if ((i2 * (m95604700470047004700470() + i2)) % f8840470047004700470 != 0) {
                f88304700470047004700470 = m9570470047004700470();
                f8850470047004700470 = m9570470047004700470();
            }
            return str;
        }

        public final Data copy(String afaToken) {
            Intrinsics.checkNotNullParameter(afaToken, "afaToken");
            return new Data(afaToken);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Data)) {
                return false;
            }
            Data data = (Data) other;
            String str = this.afaToken;
            int i = f88304700470047004700470;
            if ((i * (f886047004700470 + i)) % f8840470047004700470 != 0) {
                f88304700470047004700470 = m9570470047004700470();
                f8850470047004700470 = 76;
            }
            if (Intrinsics.areEqual(str, data.afaToken)) {
                return true;
            }
            int i2 = f88304700470047004700470;
            if ((i2 * (f886047004700470 + i2)) % f8840470047004700470 != 0) {
                f88304700470047004700470 = 72;
                f8850470047004700470 = 60;
            }
            return false;
        }

        public final String getAfaToken() {
            int i = f88304700470047004700470;
            if (((f886047004700470 + i) * i) % m95504700470047004700470() != f8850470047004700470) {
                f88304700470047004700470 = m9570470047004700470();
                f8850470047004700470 = 54;
            }
            String str = this.afaToken;
            int i2 = f88304700470047004700470;
            if ((i2 * (f886047004700470 + i2)) % f8840470047004700470 != 0) {
                f88304700470047004700470 = 61;
                f886047004700470 = 74;
            }
            return str;
        }

        public int hashCode() {
            String str = this.afaToken;
            int i = f88304700470047004700470;
            int i2 = f886047004700470;
            int i3 = f8840470047004700470;
            int i4 = ((i + i2) * i) % i3;
            int i5 = f8850470047004700470;
            if (i4 != i5) {
                if (((i2 + i) * i) % i3 != i5) {
                    f88304700470047004700470 = m9570470047004700470();
                    f8850470047004700470 = 94;
                }
                f88304700470047004700470 = m9570470047004700470();
                f8850470047004700470 = m9570470047004700470();
            }
            return str.hashCode();
        }

        public String toString() {
            String str = this.afaToken;
            if (((f88304700470047004700470 + m95604700470047004700470()) * f88304700470047004700470) % f8840470047004700470 != f8850470047004700470) {
                int iM9570470047004700470 = m9570470047004700470();
                if ((iM9570470047004700470 * (f886047004700470 + iM9570470047004700470)) % f8840470047004700470 != 0) {
                    f88304700470047004700470 = 19;
                    f8850470047004700470 = m9570470047004700470();
                }
                f88304700470047004700470 = m9570470047004700470();
                f8850470047004700470 = 93;
            }
            return "Data(afaToken=" + str + ")";
        }
    }

    static {
        int i = f877047004700470;
        if ((i * (f8750470047004700470 + i)) % m951047004700470() != 0) {
            f877047004700470 = m94904700470047004700470();
            f878047004700470 = m94904700470047004700470();
        }
        INSTANCE = new Companion(null);
        int iM94904700470047004700470 = m94904700470047004700470();
        if ((iM94904700470047004700470 * (f8750470047004700470 + iM94904700470047004700470)) % f8760470047004700470 != 0) {
            f877047004700470 = m94904700470047004700470();
            f878047004700470 = m94904700470047004700470();
        }
    }

    public AFATokenApplicationObject(Data data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
        this.type = "afa_token";
    }

    public static /* synthetic */ AFATokenApplicationObject copy$default(AFATokenApplicationObject aFATokenApplicationObject, Data data, int i, Object obj) {
        if ((i & 1) != 0) {
            data = aFATokenApplicationObject.data;
        }
        return aFATokenApplicationObject.copy(data);
    }

    /* JADX INFO: renamed from: Ѱ0470047004700470Ѱ0470, reason: contains not printable characters */
    public static int m94904700470047004700470() {
        return 25;
    }

    /* JADX INFO: renamed from: ѰѰ047004700470Ѱ0470, reason: contains not printable characters */
    public static int m9500470047004700470() {
        return 0;
    }

    /* JADX INFO: renamed from: ѰѰѰ04700470Ѱ0470, reason: contains not printable characters */
    public static int m951047004700470() {
        return 2;
    }

    /* JADX INFO: renamed from: ѰѰѰѰѰ04700470, reason: contains not printable characters */
    public static int m95204700470() {
        return 1;
    }

    public final Data component1() {
        Data data = this.data;
        int i = f877047004700470;
        if (((f8750470047004700470 + i) * i) % f8760470047004700470 != f878047004700470) {
            f877047004700470 = m94904700470047004700470();
            f878047004700470 = m94904700470047004700470();
            int i2 = f877047004700470;
            if ((i2 * (f8750470047004700470 + i2)) % f8760470047004700470 != 0) {
                f877047004700470 = m94904700470047004700470();
                f878047004700470 = m94904700470047004700470();
            }
        }
        return data;
    }

    public final AFATokenApplicationObject copy(Data data) {
        int i = f877047004700470;
        if (((f8750470047004700470 + i) * i) % f8760470047004700470 != f878047004700470) {
            f877047004700470 = m94904700470047004700470();
            f878047004700470 = m94904700470047004700470();
        }
        Intrinsics.checkNotNullParameter(data, "data");
        AFATokenApplicationObject aFATokenApplicationObject = new AFATokenApplicationObject(data);
        int i2 = f877047004700470;
        if ((i2 * (f8750470047004700470 + i2)) % f8760470047004700470 != 0) {
            f877047004700470 = 35;
            f878047004700470 = 98;
        }
        return aFATokenApplicationObject;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AFATokenApplicationObject)) {
            return false;
        }
        AFATokenApplicationObject aFATokenApplicationObject = (AFATokenApplicationObject) other;
        int i = f877047004700470;
        if ((i * (f8750470047004700470 + i)) % f8760470047004700470 != 0) {
            f877047004700470 = 27;
            f878047004700470 = m94904700470047004700470();
        }
        if (!Intrinsics.areEqual(this.data, aFATokenApplicationObject.data)) {
            return false;
        }
        int i2 = f877047004700470;
        if ((i2 * (f8750470047004700470 + i2)) % m951047004700470() != 0) {
            f877047004700470 = m94904700470047004700470();
            f878047004700470 = 93;
        }
        return true;
    }

    public final Data getData() {
        int i = f877047004700470;
        if (((f8750470047004700470 + i) * i) % m951047004700470() != f878047004700470) {
            int i2 = f877047004700470;
            if ((i2 * (f8750470047004700470 + i2)) % f8760470047004700470 != 0) {
                f877047004700470 = 3;
                f878047004700470 = 48;
            }
            f877047004700470 = 48;
            f878047004700470 = 38;
        }
        return this.data;
    }

    @Override // com.coroutines.sse.models.IApplicationObject
    public String getType() {
        return this.type;
    }

    public int hashCode() {
        Data data = this.data;
        int i = f877047004700470;
        if (((f8750470047004700470 + i) * i) % m951047004700470() != f878047004700470) {
            f877047004700470 = m94904700470047004700470();
            int iM94904700470047004700470 = m94904700470047004700470();
            int i2 = f877047004700470;
            if (((f8750470047004700470 + i2) * i2) % f8760470047004700470 != f878047004700470) {
                f877047004700470 = m94904700470047004700470();
                f878047004700470 = m94904700470047004700470();
            }
            f878047004700470 = iM94904700470047004700470;
        }
        return data.hashCode();
    }

    @Override // com.coroutines.sse.models.IApplicationObject
    public void setType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        int i = f877047004700470;
        int i2 = f8750470047004700470;
        int i3 = f8760470047004700470;
        int i4 = ((i + i2) * i) % i3;
        if ((i * (i2 + i)) % i3 != 0) {
            f877047004700470 = m94904700470047004700470();
            f878047004700470 = m94904700470047004700470();
        }
        if (i4 != m9500470047004700470()) {
            f877047004700470 = 66;
            f878047004700470 = m94904700470047004700470();
        }
        this.type = str;
    }

    public String toString() {
        Data data = this.data;
        int i = f877047004700470;
        if (((f8750470047004700470 + i) * i) % f8760470047004700470 != m9500470047004700470()) {
            f877047004700470 = 82;
            f878047004700470 = m94904700470047004700470();
        }
        return "AFATokenApplicationObject(data=" + data + ")";
    }
}
