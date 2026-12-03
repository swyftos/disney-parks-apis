package androidx.view;

import Ka.l;
import androidx.p005lifecycle.InterfaceC0867m;
import kotlin.Metadata;
import kotlin.jvm.internal.t;
import p123z0.e;
import za.G;

/* JADX INFO: compiled from: OnBackPressedDispatcher.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a;\u0010\t\u001a\u00020\u0006*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/activity/OnBackPressedDispatcher;", "Landroidx/lifecycle/m;", "owner", "", "enabled", "Lkotlin/Function1;", "Landroidx/activity/B;", "Lza/G;", "onBackPressed", "a", "(Landroidx/activity/OnBackPressedDispatcher;Landroidx/lifecycle/m;ZLKa/l;)Landroidx/activity/B;", "activity_release"}, k = 2, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class D {

    /* JADX INFO: compiled from: OnBackPressedDispatcher.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/activity/D$a", "Landroidx/activity/B;", "Lza/G;", "handleOnBackPressed", "()V", "activity_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public static final class a extends B {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ l<B, G> f5803a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(boolean z4, l<? super B, G> lVar) {
            super(z4);
            this.f5803a = lVar;
        }

        @Override // androidx.view.B
        public void handleOnBackPressed() {
            this.f5803a.invoke(this);
        }
    }

    public static final B a(OnBackPressedDispatcher onBackPressedDispatcher, InterfaceC0867m interfaceC0867m, boolean z4, l<? super B, G> lVar) {
        t.f(onBackPressedDispatcher, "<this>");
        t.f(lVar, "onBackPressed");
        a aVar = new a(z4, lVar);
        if (interfaceC0867m != null) {
            onBackPressedDispatcher.i(interfaceC0867m, aVar);
            return aVar;
        }
        onBackPressedDispatcher.h(aVar);
        return aVar;
    }

    public static /* synthetic */ B b(OnBackPressedDispatcher onBackPressedDispatcher, InterfaceC0867m interfaceC0867m, boolean z4, l lVar, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            interfaceC0867m = null;
        }
        if ((i5 & 2) != 0) {
            z4 = true;
        }
        return a(onBackPressedDispatcher, interfaceC0867m, z4, lVar);
    }
}
