package com.disney.wdpro.eservices_ui.key.mvp.model;

import com.disney.wdpro.eservices_ui.commons.data.dto.ResortConfigurationModel;
import com.disney.wdpro.eservices_ui.commons.dto.MagicBandReminderString;
import com.disney.wdpro.eservices_ui.commons.utils.ResortConfigurationHelper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0016\u0010\n\u001a\u0004\u0018\u00010\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0016\u0010\f\u001a\u0004\u0018\u00010\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\tR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\tR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\tR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/mvp/model/MagicBandReminderModel;", "", "resortConfigurationHelper", "Lcom/disney/wdpro/eservices_ui/commons/utils/ResortConfigurationHelper;", "<init>", "(Lcom/disney/wdpro/eservices_ui/commons/utils/ResortConfigurationHelper;)V", "magicBandReminderTitle", "", "getMagicBandReminderTitle", "()Ljava/lang/String;", "magicBandReminderDescription", "getMagicBandReminderDescription", "magicBandReminderPrimaryButton", "getMagicBandReminderPrimaryButton", "magicBandSecondaryButton", "getMagicBandSecondaryButton", "magicBandIconPath", "getMagicBandIconPath", "magicAccessLearnMoreDeeplink", "getMagicAccessLearnMoreDeeplink", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class MagicBandReminderModel {

    @NotNull
    private final ResortConfigurationHelper resortConfigurationHelper;

    @Inject
    public MagicBandReminderModel(@NotNull ResortConfigurationHelper resortConfigurationHelper) {
        Intrinsics.checkNotNullParameter(resortConfigurationHelper, "resortConfigurationHelper");
        this.resortConfigurationHelper = resortConfigurationHelper;
    }

    @Nullable
    public String getMagicAccessLearnMoreDeeplink() {
        ResortConfigurationModel.DigitalKeyToggles digitalKeyToggles = this.resortConfigurationHelper.getDigitalKeyToggles();
        if (digitalKeyToggles != null) {
            return digitalKeyToggles.getMagicAccessLearnMoreDeeplink();
        }
        return null;
    }

    @Nullable
    public String getMagicBandIconPath() {
        MagicBandReminderString magicBandReminderStrings = this.resortConfigurationHelper.getMagicBandReminderStrings();
        if (magicBandReminderStrings != null) {
            return magicBandReminderStrings.getIconPath();
        }
        return null;
    }

    @Nullable
    public String getMagicBandReminderDescription() {
        MagicBandReminderString magicBandReminderStrings = this.resortConfigurationHelper.getMagicBandReminderStrings();
        if (magicBandReminderStrings != null) {
            return magicBandReminderStrings.getDescription();
        }
        return null;
    }

    @Nullable
    public String getMagicBandReminderPrimaryButton() {
        MagicBandReminderString magicBandReminderStrings = this.resortConfigurationHelper.getMagicBandReminderStrings();
        if (magicBandReminderStrings != null) {
            return magicBandReminderStrings.getPrimaryButtonTitle();
        }
        return null;
    }

    @Nullable
    public String getMagicBandReminderTitle() {
        MagicBandReminderString magicBandReminderStrings = this.resortConfigurationHelper.getMagicBandReminderStrings();
        if (magicBandReminderStrings != null) {
            return magicBandReminderStrings.getTitle();
        }
        return null;
    }

    @Nullable
    public String getMagicBandSecondaryButton() {
        MagicBandReminderString magicBandReminderStrings = this.resortConfigurationHelper.getMagicBandReminderStrings();
        if (magicBandReminderStrings != null) {
            return magicBandReminderStrings.getSecondaryButtonTitle();
        }
        return null;
    }
}
