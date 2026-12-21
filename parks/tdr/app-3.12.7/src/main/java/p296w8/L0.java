package p296w8;

import Ca.e;
import Da.b;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.f;
import p144kotlin.coroutines.jvm.internal.l;
import p144kotlin.jvm.internal.C4448t;
import p283v8.ActionCreate;
import p335z8.AbstractC5819x;
import p337za.G;
import p337za.s;

/* JADX INFO: compiled from: GoodsBarcodeScanScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lw8/L0;", "", "<init>", "()V", "", "barcodeValue", "Lv8/b;", "a", "(Ljava/lang/String;)Lv8/b;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class L0 {

    /* JADX INFO: compiled from: GoodsBarcodeScanScreenActionCreator.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.flux.actions.GoodsBarcodeScanScreenActionCreator$scannedBarcode$1", f = "GoodsBarcodeScanScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class a extends l implements Ka.l<e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58385j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ String f58386k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, e<? super a> eVar) {
            super(1, eVar);
            this.f58386k = str;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return new a(this.f58386k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p283v8.a> eVar) {
            return ((a) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b.f();
            if (this.f58385j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new AbstractC5819x.BarcodeScanned(this.f58386k);
        }
    }

    public final ActionCreate a(String barcodeValue) {
        C4448t.f(barcodeValue, "barcodeValue");
        return new ActionCreate(new a(barcodeValue, null));
    }
}
