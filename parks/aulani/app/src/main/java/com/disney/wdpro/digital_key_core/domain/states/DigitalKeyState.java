package com.disney.wdpro.digital_key_core.domain.states;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpr_digital_key_plugin.utils.FooterTypeAttributes;
import com.disney.wdpro.facility.model.ResortConfigurationModel;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: DigitalKeyState.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\f\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0006R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0006R\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0006R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u0004X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0006R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0006R\u0016\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/digital_key_core/domain/states/DigitalKeyState;", "", "()V", FooterTypeAttributes.ERROR_LABEL, "", "getErrorLabel", "()Ljava/lang/String;", "footerButtons", "", "Lcom/disney/wdpro/digital_key_core/domain/states/DigitalKeyButtonInfo;", "getFooterButtons", "()Ljava/util/List;", "headerButton", "getHeaderButton", "()Lcom/disney/wdpro/digital_key_core/domain/states/DigitalKeyButtonInfo;", "headerButtonContentDescription", "getHeaderButtonContentDescription", "headerSubtitle", "getHeaderSubtitle", ResortConfigurationModel.HEADER_TITLE_KEY, "getHeaderTitle", "outlineType", "getOutlineType", "state", "getState", "type", "Lcom/disney/wdpro/digital_key_core/domain/states/TypeState;", "getType", "()Lcom/disney/wdpro/digital_key_core/domain/states/TypeState;", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public abstract class DigitalKeyState {
    private final String errorLabel;
    private final List<DigitalKeyButtonInfo> footerButtons;
    private final DigitalKeyButtonInfo headerButton;
    private final String headerButtonContentDescription;
    private final String headerSubtitle;
    private final String headerTitle;
    private final String outlineType = "none";
    private final String state;
    private final TypeState type;

    public String getState() {
        return this.state;
    }

    public TypeState getType() {
        return this.type;
    }

    public String getOutlineType() {
        return this.outlineType;
    }

    public String getHeaderTitle() {
        return this.headerTitle;
    }

    public String getHeaderSubtitle() {
        return this.headerSubtitle;
    }

    public DigitalKeyButtonInfo getHeaderButton() {
        return this.headerButton;
    }

    public String getHeaderButtonContentDescription() {
        return this.headerButtonContentDescription;
    }

    public String getErrorLabel() {
        return this.errorLabel;
    }

    public List<DigitalKeyButtonInfo> getFooterButtons() {
        return this.footerButtons;
    }
}
