package jp.tokyodisneyresort.portalapp.di.modules;

import C8.OtherTabContent;
import jp.tokyodisneyresort.portalapp.flux.stores.OtherTabContentStoreWrapper;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.s4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OtherTabContentModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Ljp/tokyodisneyresort/portalapp/di/modules/s4;", "", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/flux/stores/OtherTabContentStoreWrapper;", "c", "()Ljp/tokyodisneyresort/portalapp/flux/stores/OtherTabContentStoreWrapper;", "wrapper", "Lv8/r;", "LC8/F;", "a", "(Ljp/tokyodisneyresort/portalapp/flux/stores/OtherTabContentStoreWrapper;)Lv8/r;", "LQ7/f;", "facilityLogic", "Lw8/D3;", "b", "(LQ7/f;)Lw8/D3;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C3830s4 {
    public final p283v8.r<OtherTabContent> a(OtherTabContentStoreWrapper wrapper) {
        C4448t.f(wrapper, "wrapper");
        return new p283v8.r<>(new B8.o(), wrapper.getStore(), new p283v8.l());
    }

    public final p296w8.D3 b(Q7.f facilityLogic) {
        C4448t.f(facilityLogic, "facilityLogic");
        return new p296w8.D3(facilityLogic);
    }

    public final OtherTabContentStoreWrapper c() {
        return new OtherTabContentStoreWrapper(null, 1, null);
    }
}
