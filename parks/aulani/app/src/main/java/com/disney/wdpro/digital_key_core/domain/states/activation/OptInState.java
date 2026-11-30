package com.disney.wdpro.digital_key_core.domain.states.activation;

import android.content.Context;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.digital_key_core.R;
import com.disney.wdpro.digital_key_core.domain.models.OptIntTitle;
import com.disney.wdpro.digital_key_core.domain.states.DigitalKeyButtonInfo;
import com.disney.wdpro.digital_key_core.domain.states.DigitalKeyState;
import com.disney.wdpro.digital_key_core.domain.states.Inactive;
import com.disney.wdpro.digital_key_core.domain.states.TypeState;
import com.disney.wdpro.digital_key_core.utils.ButtonStyle;
import com.disney.wdpro.digital_key_core.utils.ConstantsKt;
import com.disney.wdpro.facility.model.ResortConfigurationModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OptInState.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0016\u0010\n\u001a\u0004\u0018\u00010\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\r\u001a\u0004\u0018\u00010\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u0016X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0010R\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/digital_key_core/domain/states/activation/OptInState;", "Lcom/disney/wdpro/digital_key_core/domain/states/DigitalKeyState;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "footerButtons", "", "Lcom/disney/wdpro/digital_key_core/domain/states/DigitalKeyButtonInfo;", "getFooterButtons", "()Ljava/util/List;", "headerButton", "getHeaderButton", "()Lcom/disney/wdpro/digital_key_core/domain/states/DigitalKeyButtonInfo;", ResortConfigurationModel.HEADER_TITLE_KEY, "", "getHeaderTitle", "()Ljava/lang/String;", "optIntTitle", "Lcom/disney/wdpro/digital_key_core/domain/models/OptIntTitle;", "getOptIntTitle", "()Lcom/disney/wdpro/digital_key_core/domain/models/OptIntTitle;", "showOptIn", "", "getShowOptIn", "()Z", "state", "getState", "type", "Lcom/disney/wdpro/digital_key_core/domain/states/TypeState;", "getType", "()Lcom/disney/wdpro/digital_key_core/domain/states/TypeState;", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class OptInState extends DigitalKeyState {
    private final Context context;
    private final boolean showOptIn;

    public OptInState(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.showOptIn = true;
    }

    @Override // com.disney.wdpro.digital_key_core.domain.states.DigitalKeyState
    public String getState() {
        return ConstantsKt.OPT_IN_STATE;
    }

    @Override // com.disney.wdpro.digital_key_core.domain.states.DigitalKeyState
    public TypeState getType() {
        return Inactive.INSTANCE;
    }

    @Override // com.disney.wdpro.digital_key_core.domain.states.DigitalKeyState
    public String getHeaderTitle() {
        return this.context.getResources().getString(R.string.opt_in_status_message);
    }

    @Override // com.disney.wdpro.digital_key_core.domain.states.DigitalKeyState
    public DigitalKeyButtonInfo getHeaderButton() {
        return new DigitalKeyButtonInfo(this.context.getResources().getString(R.string.learn_more), "learnMore", null, ButtonStyle.SECONDARY, 4, null);
    }

    public final OptIntTitle getOptIntTitle() {
        return new OptIntTitle(this.context.getResources().getString(R.string.opt_in_full_message_non_clickable), this.context.getResources().getString(R.string.opt_in_message_clickable));
    }

    public final boolean getShowOptIn() {
        return this.showOptIn;
    }

    @Override // com.disney.wdpro.digital_key_core.domain.states.DigitalKeyState
    public List<DigitalKeyButtonInfo> getFooterButtons() {
        return CollectionsKt.listOf(new DigitalKeyButtonInfo[]{new DigitalKeyButtonInfo(this.context.getResources().getString(R.string.no_not_now), "optInDenied", null, null, 12, null), new DigitalKeyButtonInfo(this.context.getResources().getString(R.string.yes_i_agree), "optInApproved", null, null, 12, null)});
    }
}
