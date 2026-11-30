package com.disney.wdpro.digital_key_core.di;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.squareup.otto.StickyEventBus;
import dagger.Subcomponent;
import kotlin.Metadata;

/* JADX INFO: compiled from: KeyCommonsComponent.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Subcomponent
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/digital_key_core/di/KeyCommonsComponent;", "", "getStickyEventBus", "Lcom/squareup/otto/StickyEventBus;", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public interface KeyCommonsComponent {
    StickyEventBus getStickyEventBus();
}
