package iq0;

import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import gq0.c;
import hq0.e;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bR\u001b\u0010\u000f\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u0012"}, d2 = {"Liq0/a;", "Lhq0/e;", "Lgq0/a;", EADetailsManagerImpl.TYPE, "", "Lhq0/a;", "children", "<init>", "(Lgq0/a;Ljava/util/List;)V", "", "e", "()Z", "f", "Lkotlin/Lazy;", "getLoose", "loose", "g", "a", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public final class a extends e {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final Lazy loose;

    /* JADX INFO: renamed from: iq0.a$a, reason: collision with other inner class name and from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Liq0/a$a;", "", "<init>", "()V", "Lhq0/a;", "node", "", "b", "(Lhq0/a;)Z", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean b(hq0.a node) {
            Iterator<hq0.a> it = node.getChildren().iterator();
            int i = 0;
            boolean z = false;
            while (it.hasNext()) {
                gq0.a aVar = it.next().getCom.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl.TYPE java.lang.String();
                if (Intrinsics.areEqual(aVar, gq0.e.q)) {
                    i++;
                } else {
                    if (Intrinsics.areEqual(aVar, gq0.e.A) ? true : Intrinsics.areEqual(aVar, gq0.e.D) ? true : Intrinsics.areEqual(aVar, gq0.e.N)) {
                        continue;
                    } else {
                        if (z && i > 1) {
                            return true;
                        }
                        i = 0;
                        z = true;
                    }
                }
            }
            return false;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 0}, xi = 48)
    static final class b extends Lambda implements Function0<Boolean> {
        b() {
            super(0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Boolean m284invoke() {
            return Boolean.valueOf(a.this.e());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull gq0.a aVar, @NotNull List<? extends hq0.a> list) {
        super(aVar, list);
        Intrinsics.checkNotNullParameter(aVar, EADetailsManagerImpl.TYPE);
        Intrinsics.checkNotNullParameter(list, "children");
        this.loose = LazyKt.lazy(LazyThreadSafetyMode.NONE, new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean e() {
        if (INSTANCE.b(this)) {
            return true;
        }
        for (hq0.a aVar : getChildren()) {
            if (Intrinsics.areEqual(aVar.getCom.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl.TYPE java.lang.String(), c.LIST_ITEM) && INSTANCE.b(aVar)) {
                return true;
            }
        }
        return false;
    }
}
