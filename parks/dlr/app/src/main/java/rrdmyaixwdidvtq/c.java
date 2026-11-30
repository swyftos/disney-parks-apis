package rrdmyaixwdidvtq;

import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import com.inmobile.InMobileException;
import com.inmobile.MMEConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\b\u0003\u0004\u0005\u0006\u0007\b\t\n¨\u0006\u000b"}, d2 = {"Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "", "Companion", "Lcom/inmobile/sse/datacollection/providers/CollectionOk;", "Lcom/inmobile/sse/datacollection/providers/GeneralError;", "Lcom/inmobile/sse/datacollection/providers/InMobileCollectionError;", "Lcom/inmobile/sse/datacollection/providers/LackingDisclosure;", "Lcom/inmobile/sse/datacollection/providers/NoProvider;", "Lcom/inmobile/sse/datacollection/providers/NotApplicable;", "Lcom/inmobile/sse/datacollection/providers/PermissionDenied;", "Lcom/inmobile/sse/datacollection/providers/Unsupported;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface c {

    @NotNull
    public static final a a = a.a;
    public static final int b = 96;
    public static final int c;
    public static final int d = 1;
    public static final int e = 2;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000b\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\t¢\u0006\u0004\b\u0016\u0010\fJ\r\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0011¨\u0006\u0018"}, d2 = {"Lcom/inmobile/sse/datacollection/providers/CollectionResult$Companion;", "", "<init>", "()V", "Lcom/inmobile/MMEConstants$DISCLOSURES;", "disclosure", "Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "disclosureRequired", "(Lcom/inmobile/MMEConstants$DISCLOSURES;)Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "", "message", "generalError", "(Ljava/lang/String;)Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "", "throwable", "(Ljava/lang/Throwable;)Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "notApplicable", "()Lcom/inmobile/sse/datacollection/providers/CollectionResult;", ServicesConstants.VALUE, "ok", "(Ljava/lang/Object;)Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "permission", "permissionDenied", "unsupported", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        public static final /* synthetic */ a a = new a();
        public static int b = 55;
        public static int c = 0;
        public static int d = 1;
        public static int e = 2;

        static {
            int i = b;
            if ((i * (d + i)) % e != 0) {
                b = c();
                c = 43;
            }
        }

        private a() {
        }

        public static int a() {
            return 2;
        }

        public static int b() {
            return 1;
        }

        public static int c() {
            return 26;
        }

        @NotNull
        public final c d(@NotNull Throwable th) {
            Intrinsics.checkNotNullParameter(th, "throwable");
            if (!(th instanceof InMobileException)) {
                return new jq0.b(Reflection.getOrCreateKotlinClass(th.getClass()).getSimpleName() + ": " + th.getMessage());
            }
            int i = b;
            if ((i * (d + i)) % e != 0) {
                b = 23;
                c = 75;
            }
            jq0.j jVar = new jq0.j((InMobileException) th);
            int i2 = b;
            if (((d + i2) * i2) % e != c) {
                b = 57;
                c = c();
            }
            return jVar;
        }

        @NotNull
        public final c e(@NotNull MMEConstants.DISCLOSURES disclosures) {
            Intrinsics.checkNotNullParameter(disclosures, "disclosure");
            int iC = c();
            if ((iC * (d + iC)) % e != 0) {
                b = c();
                c = 23;
            }
            return new jq0.g(disclosures);
        }

        @NotNull
        public final c f(@Nullable Object obj) {
            int i = b;
            if (((d + i) * i) % a() != c) {
                b = 24;
                c = 6;
            }
            return new jq0.k(obj);
        }

        @NotNull
        public final c g(@NotNull String str) {
            int i = b;
            if (((d + i) * i) % a() != c) {
                b = c();
                c = 56;
            }
            Intrinsics.checkNotNullParameter(str, "permission");
            jq0.i iVar = new jq0.i(str);
            int i2 = b;
            if ((i2 * (b() + i2)) % e != 0) {
                b = 49;
                c = 4;
            }
            return iVar;
        }

        @NotNull
        public final c h() {
            return jq0.a.f;
        }
    }

    static {
        int i = b;
        int i2 = d;
        int i3 = (i + i2) * i;
        int i4 = i * (i2 + i);
        int i5 = e;
        if (i4 % i5 != 0) {
            c = 78;
        }
        if (i3 % i5 != c) {
            c = 69;
        }
    }
}
