package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.MessageDetailScreenStore;
import jp.tokyodisneyresort.portalapp.ui.news.MessageDetailActivity;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: MessageDetailScreenModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Ljp/tokyodisneyresort/portalapp/di/modules/X2;", "", "<init>", "()V", "Lv8/d;", "dispatcher", "Landroidx/lifecycle/I;", "b", "(Lv8/d;)Landroidx/lifecycle/I;", "Ljp/tokyodisneyresort/portalapp/ui/news/MessageDetailActivity;", "activity", "Landroidx/lifecycle/K$b;", "viewModelFactory", "Ljp/tokyodisneyresort/portalapp/flux/stores/MessageDetailScreenStore;", "a", "(Ljp/tokyodisneyresort/portalapp/ui/news/MessageDetailActivity;Landroidx/lifecycle/K$b;)Ljp/tokyodisneyresort/portalapp/flux/stores/MessageDetailScreenStore;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class X2 {
    public final MessageDetailScreenStore a(MessageDetailActivity activity, androidx.lifecycle.K.b viewModelFactory) {
        C4448t.f(activity, "activity");
        C4448t.f(viewModelFactory, "viewModelFactory");
        return (MessageDetailScreenStore) new androidx.p013lifecycle.K(activity, viewModelFactory).a(MessageDetailScreenStore.class);
    }

    public final androidx.p013lifecycle.I b(p283v8.d dispatcher) {
        C4448t.f(dispatcher, "dispatcher");
        return new MessageDetailScreenStore(dispatcher);
    }
}
