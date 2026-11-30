package com.disney.wdpro.digital_key_core.domain.states.activation;

import android.content.Context;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpr_digital_key_plugin.utils.FooterTypeAttributes;
import com.disney.wdpro.digital_key_core.R;
import com.disney.wdpro.digital_key_core.domain.states.DigitalKeyButtonInfo;
import com.disney.wdpro.digital_key_core.domain.states.DigitalKeyState;
import com.disney.wdpro.digital_key_core.domain.states.Inactive;
import com.disney.wdpro.digital_key_core.domain.states.TypeState;
import com.disney.wdpro.digital_key_core.utils.ButtonStyle;
import com.disney.wdpro.digital_key_core.utils.ConstantsKt;
import com.disney.wdpro.digital_key_core.utils.Error;
import com.disney.wdpro.facility.model.ResortConfigurationModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActivationHardStopState.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\fR\u0014\u0010\u0014\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\fR\u0014\u0010\u0016\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/digital_key_core/domain/states/activation/ActivationHardStopState;", "Lcom/disney/wdpro/digital_key_core/domain/states/DigitalKeyState;", "context", "Landroid/content/Context;", "error", "Lcom/disney/wdpro/digital_key_core/utils/Error;", "(Landroid/content/Context;Lcom/disney/wdpro/digital_key_core/utils/Error;)V", "getError", "()Lcom/disney/wdpro/digital_key_core/utils/Error;", FooterTypeAttributes.ERROR_LABEL, "", "getErrorLabel", "()Ljava/lang/String;", "footerButtons", "", "Lcom/disney/wdpro/digital_key_core/domain/states/DigitalKeyButtonInfo;", "getFooterButtons", "()Ljava/util/List;", ResortConfigurationModel.HEADER_TITLE_KEY, "getHeaderTitle", "state", "getState", "type", "Lcom/disney/wdpro/digital_key_core/domain/states/TypeState;", "getType", "()Lcom/disney/wdpro/digital_key_core/domain/states/TypeState;", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class ActivationHardStopState extends DigitalKeyState {
    private final Context context;
    private final Error error;

    public ActivationHardStopState(Context context, Error error) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(error, "error");
        this.context = context;
        this.error = error;
    }

    public final Error getError() {
        return this.error;
    }

    @Override // com.disney.wdpro.digital_key_core.domain.states.DigitalKeyState
    public String getState() {
        return ConstantsKt.ACTIVATION_HARD_STOP_STATE;
    }

    @Override // com.disney.wdpro.digital_key_core.domain.states.DigitalKeyState
    public TypeState getType() {
        return Inactive.INSTANCE;
    }

    @Override // com.disney.wdpro.digital_key_core.domain.states.DigitalKeyState
    public String getHeaderTitle() {
        String string = this.context.getResources().getString(R.string.activation_hard_stop_error_message);
        Intrinsics.checkNotNullExpressionValue(string, "context.resources.getStr…_hard_stop_error_message)");
        return string;
    }

    @Override // com.disney.wdpro.digital_key_core.domain.states.DigitalKeyState
    public List<DigitalKeyButtonInfo> getFooterButtons() {
        return CollectionsKt.listOf(new DigitalKeyButtonInfo(this.context.getResources().getString(R.string.call_guest_services), "callGuestServices", null, ButtonStyle.PRIMARY_ERROR, 4, null));
    }

    @Override // com.disney.wdpro.digital_key_core.domain.states.DigitalKeyState
    public String getErrorLabel() {
        String string = this.context.getResources().getString(R.string.error_hard_stop_prefix, this.error.getCode());
        Intrinsics.checkNotNullExpressionValue(string, "context.resources.getStr…_stop_prefix, error.code)");
        return string;
    }
}
