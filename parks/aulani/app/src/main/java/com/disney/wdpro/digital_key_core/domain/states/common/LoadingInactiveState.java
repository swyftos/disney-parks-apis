package com.disney.wdpro.digital_key_core.domain.states.common;

import android.content.Context;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.digital_key_core.R;
import com.disney.wdpro.digital_key_core.domain.states.DigitalKeyState;
import com.disney.wdpro.digital_key_core.domain.states.Inactive;
import com.disney.wdpro.digital_key_core.domain.states.TypeState;
import com.disney.wdpro.digital_key_core.utils.ConstantsKt;
import com.disney.wdpro.facility.model.ResortConfigurationModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoadingInactiveState.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\t\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\bR\u0016\u0010\r\u001a\u0004\u0018\u00010\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/digital_key_core/domain/states/common/LoadingInactiveState;", "Lcom/disney/wdpro/digital_key_core/domain/states/DigitalKeyState;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", ResortConfigurationModel.HEADER_TITLE_KEY, "", "getHeaderTitle", "()Ljava/lang/String;", "outlineType", "getOutlineType", "state", "getState", "type", "Lcom/disney/wdpro/digital_key_core/domain/states/TypeState;", "getType", "()Lcom/disney/wdpro/digital_key_core/domain/states/TypeState;", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class LoadingInactiveState extends DigitalKeyState {
    private final Context context;

    public LoadingInactiveState(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.disney.wdpro.digital_key_core.domain.states.DigitalKeyState
    public String getState() {
        return ConstantsKt.LOADING_INACTIVE_STATE;
    }

    @Override // com.disney.wdpro.digital_key_core.domain.states.DigitalKeyState
    public TypeState getType() {
        return Inactive.INSTANCE;
    }

    @Override // com.disney.wdpro.digital_key_core.domain.states.DigitalKeyState
    public String getHeaderTitle() {
        return this.context.getResources().getString(R.string.wait_to_unlock_door);
    }

    @Override // com.disney.wdpro.digital_key_core.domain.states.DigitalKeyState
    public String getOutlineType() {
        return "loading";
    }
}
