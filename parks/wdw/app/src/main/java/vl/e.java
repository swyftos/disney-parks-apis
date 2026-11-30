package vl;

import androidx.lifecycle.m0;
import androidx.lifecycle.q1;
import androidx.lifecycle.r1;
import com.disney.wdpro.commons.t;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.google.common.base.p;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006¢\u0006\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lvl/e;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/android/mdx/dashboard/commands/a;", "myPlansIDCManager", "<init>", "(Lcom/disney/wdpro/android/mdx/dashboard/commands/a;)V", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "s", "()Landroidx/lifecycle/m0;", "resortItem", "Landroidx/lifecycle/m0;", "wdw-bundle-8.26.1-unsigned_20261022.2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e extends r1 {

    @NotNull
    private final m0<ResortItem> resortItem;

    @Inject
    public e(@NotNull com.disney.wdpro.android.mdx.dashboard.commands.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "myPlansIDCManager");
        this.resortItem = q1.g(new com.disney.wdpro.commons.livedata.a(aVar.d()), new Function1() { // from class: vl.d
            public final Object invoke(Object obj) {
                return e.t((t) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ResortItem t(t tVar) {
        if (tVar.isSuccess()) {
            return (ResortItem) ((p) tVar.getPayload()).h();
        }
        return null;
    }

    @NotNull
    public final m0<ResortItem> s() {
        return this.resortItem;
    }
}
