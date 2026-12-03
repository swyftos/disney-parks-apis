package jp.tokyodisneyresort.portalapp.firebase;

import Pa.f;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.collections.M;
import kotlin.jvm.internal.t;
import p047q6.e;
import p050r6.c;
import v8.b;
import za.q;
import za.w;

/* JADX INFO: compiled from: DevLoginUtil.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0006\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Ljp/tokyodisneyresort/portalapp/firebase/DevLoginUtil;", "", "<init>", "()V", "", "id", "a", "(Ljava/lang/String;)Ljava/lang/String;", "DevUserLoginErrorException", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DevLoginUtil {
    public static final DevLoginUtil a = new DevLoginUtil();

    /* JADX INFO: compiled from: DevLoginUtil.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Ljp/tokyodisneyresort/portalapp/firebase/DevLoginUtil$DevUserLoginErrorException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class DevUserLoginErrorException extends Exception {
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.firebase.DevLoginUtil$a, reason: from toString */
    /* JADX INFO: compiled from: DevLoginUtil.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u000e\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u0004R\u001a\u0010\u0010\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u000f\u0010\u0004¨\u0006\u0011"}, d2 = {"Ljp/tokyodisneyresort/portalapp/firebase/DevLoginUtil$a;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "id", "b", "swid", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class DevUser {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @c("id")
        private final String id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @c("swid")
        private final String swid;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getSwid() {
            return this.swid;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DevUser)) {
                return false;
            }
            DevUser devUser = (DevUser) other;
            return t.a(this.id, devUser.id) && t.a(this.swid, devUser.swid);
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + this.swid.hashCode();
        }

        public String toString() {
            return "DevUser(id=" + this.id + ", swid=" + this.swid + ")";
        }
    }

    private DevLoginUtil() {
    }

    public final String a(String id) throws DevUserLoginErrorException {
        t.f(id, "id");
        DevUser[] devUserArr = (DevUser[]) new e().h(b.a.q(), DevUser[].class);
        if (devUserArr != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(f.c(M.d(devUserArr.length), 16));
            for (DevUser devUser : devUserArr) {
                q qVarA = w.a(devUser.getId(), devUser.getSwid());
                linkedHashMap.put(qVarA.c(), qVarA.d());
            }
            String str = (String) linkedHashMap.get(id);
            if (str != null) {
                return str;
            }
        }
        throw new DevUserLoginErrorException();
    }
}
