package p000;

import com.assaabloy.mobilekeys.api.SeosResource;
import com.assaabloy.seos.access.apdu.ApduCommand;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.αδααδαδ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0207 extends Lambda implements Function0<ApduCommand> {

    /* JADX INFO: renamed from: њ045Aњ045A045A045A045A, reason: contains not printable characters */
    public final /* synthetic */ SeosResource f731045A045A045A045A045A;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0207(SeosResource seosResource) {
        super(0);
        this.f731045A045A045A045A045A = seosResource;
    }

    public final ApduCommand invoke() {
        return this.f731045A045A045A045A045A.read();
    }
}
