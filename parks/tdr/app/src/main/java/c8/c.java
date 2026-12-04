package C8;

import A8.EnumC0271f;
import D8.C0301c;
import java.util.Arrays;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: CreditInfoScreenReducer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ_\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b26\u0010\u000f\u001a\u001c\u0012\u0018\b\u0001\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u00060\u000e0\r\"\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u00060\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"LC8/c;", "Lw8/r;", "LD8/c;", "<init>", "()V", "state", "Lp7/a;", "Lw8/i;", "action", "d", "(LD8/c;Lp7/a;)LD8/c;", "", "error", "", "Lkotlin/Function0;", "actions", "", "errorTag", "c", "(LD8/c;Ljava/lang/Throwable;[LKa/a;Ljava/lang/String;)LD8/c;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class c extends p066w8.r<C0301c> {
    @Override // p066w8.r
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public C0301c a(C0301c state, Throwable error, Ka.a<? extends p7.a<C0301c, p066w8.i>>[] actions, String errorTag) {
        C1346t.f(state, "state");
        C1346t.f(error, "error");
        C1346t.f(actions, "actions");
        C1346t.f(errorTag, "errorTag");
        state.i(new B8.a<>(error, (Ka.a[]) Arrays.copyOf(actions, actions.length), null, 4, null));
        return state;
    }

    @Override // p066w8.r
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public C0301c b(C0301c state, p7.a<C0301c, p066w8.i> action) {
        C1346t.f(state, "state");
        C1346t.f(action, "action");
        p066w8.i iVar = (p066w8.i) action.a;
        if (iVar == EnumC0271f.INITIALIZE) {
            state.n(((C0301c) action.b).getCreditStep());
            state.l(((C0301c) action.b).getIsCardExists());
            state.m(((C0301c) action.b).getCreditCardResponse());
            state.j(((C0301c) action.b).getIsCardChanged());
            return state;
        }
        if (iVar == EnumC0271f.REGISTER) {
            state.l(((C0301c) action.b).getIsCardExists());
            state.m(((C0301c) action.b).getCreditCardResponse());
            state.n(state.getCreditStep() != ((C0301c) action.b).getCreditStep() ? ((C0301c) action.b).getCreditStep() : null);
            state.j(((C0301c) action.b).getIsCardChanged());
            return state;
        }
        if (iVar == EnumC0271f.DELETE) {
            state.l(((C0301c) action.b).getIsCardExists());
            state.m(((C0301c) action.b).getCreditCardResponse());
            state.j(((C0301c) action.b).getIsCardChanged());
            state.k(((C0301c) action.b).getIsCardDeleted());
            return state;
        }
        if (iVar == EnumC0271f.CLEAR_CARD_DELETED) {
            state.k(false);
            return state;
        }
        if (iVar == EnumC0271f.CLEAR_ERROR) {
            state.i(null);
        }
        return state;
    }
}
