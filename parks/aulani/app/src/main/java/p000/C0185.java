package p000;

import com.assaabloy.mobilekeys.api.MobileKeys;
import com.assaabloy.mobilekeys.api.MobileKeysException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.αααδδαδ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0185 extends Lambda implements Function0<C0538> {

    /* JADX INFO: renamed from: Ѷ04760476ѶѶѶѶ, reason: contains not printable characters */
    public final /* synthetic */ MobileKeys f66204760476;

    /* JADX INFO: renamed from: ѶѶ0476ѶѶѶѶ, reason: contains not printable characters */
    public final /* synthetic */ C0226 f6630476;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0185(C0226 c0226, MobileKeys mobileKeys) {
        super(0);
        this.f6630476 = c0226;
        this.f66204760476 = mobileKeys;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.MobileKeysException */
    /* JADX INFO: renamed from: Й04190419Й0419Й0419, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final C0538 invoke() throws MobileKeysException {
        C0538 c0538 = new C0538(this.f66204760476, this.f6630476.f78304760476);
        c0538.m20950468();
        return c0538;
    }
}
