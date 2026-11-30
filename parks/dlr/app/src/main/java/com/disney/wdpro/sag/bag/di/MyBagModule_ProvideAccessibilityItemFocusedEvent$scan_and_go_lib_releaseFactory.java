package com.disney.wdpro.sag.bag.di;

import com.disney.wdpro.sag.common.adapter.OnAccessibilityItemFocusedEvent;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class MyBagModule_ProvideAccessibilityItemFocusedEvent$scan_and_go_lib_releaseFactory implements e<OnAccessibilityItemFocusedEvent> {
    private final MyBagModule module;

    private MyBagModule_ProvideAccessibilityItemFocusedEvent$scan_and_go_lib_releaseFactory(MyBagModule myBagModule) {
        this.module = myBagModule;
    }

    public static MyBagModule_ProvideAccessibilityItemFocusedEvent$scan_and_go_lib_releaseFactory create(MyBagModule myBagModule) {
        return new MyBagModule_ProvideAccessibilityItemFocusedEvent$scan_and_go_lib_releaseFactory(myBagModule);
    }

    public static OnAccessibilityItemFocusedEvent provideAccessibilityItemFocusedEvent$scan_and_go_lib_release(MyBagModule myBagModule) {
        return (OnAccessibilityItemFocusedEvent) i.e(myBagModule.provideAccessibilityItemFocusedEvent$scan_and_go_lib_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OnAccessibilityItemFocusedEvent m121get() {
        return provideAccessibilityItemFocusedEvent$scan_and_go_lib_release(this.module);
    }
}
