package p221qb;

import java.io.IOException;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p247sb.a;
import p314y0.e;

/* JADX INFO: renamed from: qb.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Authenticator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007J#\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lqb/b;", "", "Lqb/F;", "route", "Lqb/D;", "response", "Lqb/B;", "a", "(Lqb/F;Lqb/D;)Lqb/B;", "okhttp"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public interface InterfaceC4862b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = Companion.f50571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final InterfaceC4862b f50569b = new Companion.C0474a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final InterfaceC4862b f50570c = new a(null, 1, null);

    /* JADX INFO: renamed from: qb.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Authenticator.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0001R\u0017\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\u0001¨\u0006\t"}, d2 = {"Lqb/b$a;", "", "<init>", "()V", "Lqb/b;", "JAVA_NET_AUTHENTICATOR", "Lqb/b;", "NONE", "a", "okhttp"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f50571a = new Companion();

        /* JADX INFO: renamed from: qb.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Authenticator.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lqb/b$a$a;", "Lqb/b;", "<init>", "()V", "Lqb/F;", "route", "Lqb/D;", "response", "Lqb/B;", "a", "(Lqb/F;Lqb/D;)Lqb/B;", "okhttp"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
        private static final class C0474a implements InterfaceC4862b {
            @Override // p221qb.InterfaceC4862b
            public B a(F route, D response) {
                C4448t.f(response, "response");
                return null;
            }
        }

        private Companion() {
        }
    }

    B a(F route, D response) throws IOException;
}
