package com.onetrust.otpublishers.headless.UI.fragment;

import com.onetrust.otpublishers.headless.UI.viewmodel.OTSDKListViewModel;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "invoke", "(Ljava/lang/String;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 6, 0}, xi = 48)
public final class j extends Lambda implements Function1<String, Boolean> {
    public final /* synthetic */ OTSDKListFragment a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(OTSDKListFragment oTSDKListFragment) {
        super(1);
        this.a = oTSDKListFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public Boolean invoke(String str) {
        String it = str;
        Intrinsics.checkNotNullParameter(it, "it");
        OTSDKListViewModel oTSDKListViewModelC = this.a.c();
        oTSDKListViewModelC.getClass();
        return Boolean.valueOf(it == null ? false : oTSDKListViewModelC.a.b(it));
    }
}
