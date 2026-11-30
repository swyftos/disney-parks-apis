package com.disney.wdpro.digital_key_core.di;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.digital_key_core.services.ActivationService;
import com.disney.wdpro.digital_key_core.services.DigitalKeyService;
import dagger.Subcomponent;
import kotlin.Metadata;

/* JADX INFO: compiled from: DigitalKeyComponent.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Subcomponent
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0006H&¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/digital_key_core/di/DigitalKeyComponent;", "", "inject", "", "service", "Lcom/disney/wdpro/digital_key_core/services/ActivationService;", "Lcom/disney/wdpro/digital_key_core/services/DigitalKeyService;", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public interface DigitalKeyComponent {
    void inject(ActivationService service);

    void inject(DigitalKeyService service);
}
