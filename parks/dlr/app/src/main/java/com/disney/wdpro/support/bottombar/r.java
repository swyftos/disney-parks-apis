package com.disney.wdpro.support.bottombar;

import androidx.fragment.app.Fragment;
import com.disney.wdpro.park.linking.m;
import com.disney.wdpro.park.linking.s;
import com.disney.wdpro.park.linking.z;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import y70.c;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b'\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/park/di/r;", "", "Companion", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class r {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.disney.wdpro.park.di.r$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/park/di/r$a;", "", "<init>", "()V", "Lcom/disney/wdpro/park/linking/z;", "a", "()Lcom/disney/wdpro/park/linking/z;", "b", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: com.disney.wdpro.park.di.r$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J%\u0010\u0006\u001a\u00020\u00052\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/disney/wdpro/park/di/r$a$a", "Lcom/disney/wdpro/park/linking/z;", "", "", "data", "Landroidx/fragment/app/Fragment;", "a", "(Ljava/util/Map;)Landroidx/fragment/app/Fragment;", "Ly70/c;", "getType", "()Ly70/c;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class C0010a implements z {
            C0010a() {
            }

            @Override // com.disney.wdpro.park.linking.z
            public Fragment a(Map<String, String> data) {
                return new m();
            }

            @Override // com.disney.wdpro.park.linking.z
            public c getType() {
                return c.CAMERA_VIEW;
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.park.di.r$a$b */
        @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J%\u0010\u0006\u001a\u00020\u00052\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/disney/wdpro/park/di/r$a$b", "Lcom/disney/wdpro/park/linking/z;", "", "", "data", "Landroidx/fragment/app/Fragment;", "a", "(Ljava/util/Map;)Landroidx/fragment/app/Fragment;", "Ly70/c;", "getType", "()Ly70/c;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class b implements z {
            b() {
            }

            @Override // com.disney.wdpro.park.linking.z
            public Fragment a(Map<String, String> data) {
                return new s();
            }

            @Override // com.disney.wdpro.park.linking.z
            public c getType() {
                return c.MANUAL_ENTRY_VIEW;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final z a() {
            return new C0010a();
        }

        @JvmStatic
        @NotNull
        public final z b() {
            return new b();
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final z a() {
        return INSTANCE.a();
    }

    @JvmStatic
    @NotNull
    public static final z b() {
        return INSTANCE.b();
    }
}
