package jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring;

import android.content.Context;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.EnumC4875b;

/* JADX INFO: compiled from: StandbyPassScreenBrazeLogCustomTracker.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0004¨\u0006\n"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/d;", "", "Ls7/b;", "q", "()Ls7/b;", "attractionScreenName", "i", "shopScreenName", "j", "restaurantScreenName", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface d {

    /* JADX INFO: compiled from: StandbyPassScreenBrazeLogCustomTracker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        public static void a(d dVar, Context context, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar) {
            EnumC4875b enumC4875bQ;
            C4448t.f(context, "context");
            int i10 = bVar == null ? -1 : b.f44189a[bVar.ordinal()];
            if (i10 == 1) {
                enumC4875bQ = dVar.q();
            } else if (i10 != 2) {
                enumC4875bQ = i10 != 3 ? null : dVar.j();
            } else {
                enumC4875bQ = dVar.i();
            }
            if (enumC4875bQ != null) {
                C4877d.f51552a.k(context, enumC4875bQ);
            }
        }
    }

    /* JADX INFO: compiled from: StandbyPassScreenBrazeLogCustomTracker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f44189a;

        static {
            int[] iArr = new int[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.values().length];
            try {
                iArr[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.f44173g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.f44175i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.f44176j.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f44189a = iArr;
        }
    }

    EnumC4875b i();

    EnumC4875b j();

    EnumC4875b q();
}
