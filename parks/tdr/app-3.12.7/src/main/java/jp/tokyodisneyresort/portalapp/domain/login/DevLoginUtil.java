package jp.tokyodisneyresort.portalapp.domain.login;

import Ia.b;
import Ua.C1878d;
import android.content.Context;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p165m6.e;
import p177n6.c;
import p337za.r;
import p337za.s;

/* JADX INFO: compiled from: DevLoginUtil.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\b\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/login/DevLoginUtil;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "id", "a", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "DevUserLoginErrorException", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DevLoginUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final DevLoginUtil f40013a = new DevLoginUtil();

    /* JADX INFO: compiled from: DevLoginUtil.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/login/DevLoginUtil$DevUserLoginErrorException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class DevUserLoginErrorException extends Exception {
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.domain.login.DevLoginUtil$a, reason: from toString */
    /* JADX INFO: compiled from: DevLoginUtil.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u000e\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u0004R\u001a\u0010\u0010\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u000f\u0010\u0004¨\u0006\u0011"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/login/DevLoginUtil$a;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "id", "b", "swid", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class DevUser {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        @c("id")
        private final String id;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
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
            return C4448t.a(this.id, devUser.id) && C4448t.a(this.swid, devUser.swid);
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

    public final String a(Context context, String id) throws DevUserLoginErrorException {
        Object objB;
        DevUser devUser;
        C4448t.f(context, "context");
        C4448t.f(id, "id");
        String swid = null;
        try {
            r.Companion companion = r.INSTANCE;
            InputStream inputStreamOpen = context.getAssets().open("swid.json");
            C4448t.e(inputStreamOpen, "open(...)");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, C1878d.UTF_8), 8192);
            try {
                DevUser[] devUserArr = (DevUser[]) new e().g(bufferedReader, DevUser[].class);
                b.a(bufferedReader, null);
                objB = r.b(devUserArr);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    b.a(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            r.Companion companion2 = r.INSTANCE;
            objB = r.b(s.a(th3));
        }
        if (r.g(objB)) {
            objB = null;
        }
        DevUser[] devUserArr2 = (DevUser[]) objB;
        if (devUserArr2 != null) {
            int length = devUserArr2.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    devUser = null;
                    break;
                }
                devUser = devUserArr2[i10];
                if (C4448t.a(devUser.getId(), id)) {
                    break;
                }
                i10++;
            }
            if (devUser != null) {
                swid = devUser.getSwid();
            }
        }
        if (swid != null) {
            return swid;
        }
        throw new DevUserLoginErrorException();
    }
}
