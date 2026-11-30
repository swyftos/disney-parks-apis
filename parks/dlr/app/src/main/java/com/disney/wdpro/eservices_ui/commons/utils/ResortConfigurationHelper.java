package com.disney.wdpro.eservices_ui.commons.utils;

import com.disney.wdpro.eservices_ui.commons.data.dto.ResortConfigurationModel;
import com.disney.wdpro.eservices_ui.commons.data.repository.ResortConfigurationRepository;
import com.disney.wdpro.eservices_ui.commons.dto.DigitalKeyStrings;
import com.disney.wdpro.eservices_ui.commons.dto.DigitalKeyStringsKt;
import com.disney.wdpro.eservices_ui.commons.dto.MagicBandReminderString;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Singleton
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010B\u001a\u00020CJ\u0012\u0010D\u001a\u00020C2\b\u0010E\u001a\u0004\u0018\u00010FH\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010$\u001a\u0004\u0018\u00010%X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001c\u0010*\u001a\u0004\u0018\u00010+X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001c\u00100\u001a\u0004\u0018\u000101X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001c\u00106\u001a\u0004\u0018\u000107X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001c\u0010<\u001a\u0004\u0018\u00010=X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010A¨\u0006G"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/utils/ResortConfigurationHelper;", "", "resortConfigurationRepository", "Lcom/disney/wdpro/eservices_ui/commons/data/repository/ResortConfigurationRepository;", "<init>", "(Lcom/disney/wdpro/eservices_ui/commons/data/repository/ResortConfigurationRepository;)V", "digitalKeyToggles", "Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$DigitalKeyToggles;", "getDigitalKeyToggles", "()Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$DigitalKeyToggles;", "setDigitalKeyToggles", "(Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$DigitalKeyToggles;)V", "folioToggles", "Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$FolioToggles;", "getFolioToggles", "()Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$FolioToggles;", "setFolioToggles", "(Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$FolioToggles;)V", "olciToggles", "Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$OlciToggles;", "getOlciToggles", "()Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$OlciToggles;", "setOlciToggles", "(Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$OlciToggles;)V", "dineToggles", "Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$DineToggles;", "getDineToggles", "()Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$DineToggles;", "setDineToggles", "(Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$DineToggles;)V", "dtrToggles", "Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$DTRToggles;", "getDtrToggles", "()Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$DTRToggles;", "setDtrToggles", "(Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$DTRToggles;)V", "resortUIToggles", "Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$ResortUIToggles;", "getResortUIToggles", "()Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$ResortUIToggles;", "setResortUIToggles", "(Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$ResortUIToggles;)V", "checkoutToggles", "Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$CheckoutToggles;", "getCheckoutToggles", "()Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$CheckoutToggles;", "setCheckoutToggles", "(Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$CheckoutToggles;)V", "magicBandToggles", "Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$MagicBandsToggles;", "getMagicBandToggles", "()Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$MagicBandsToggles;", "setMagicBandToggles", "(Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$MagicBandsToggles;)V", "digitalKeyStrings", "Lcom/disney/wdpro/eservices_ui/commons/dto/DigitalKeyStrings;", "getDigitalKeyStrings", "()Lcom/disney/wdpro/eservices_ui/commons/dto/DigitalKeyStrings;", "setDigitalKeyStrings", "(Lcom/disney/wdpro/eservices_ui/commons/dto/DigitalKeyStrings;)V", "magicBandReminderStrings", "Lcom/disney/wdpro/eservices_ui/commons/dto/MagicBandReminderString;", "getMagicBandReminderStrings", "()Lcom/disney/wdpro/eservices_ui/commons/dto/MagicBandReminderString;", "setMagicBandReminderStrings", "(Lcom/disney/wdpro/eservices_ui/commons/dto/MagicBandReminderString;)V", "load", "", "getResortConfiguration", "model", "Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel;", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ResortConfigurationHelper {

    @Nullable
    private ResortConfigurationModel.CheckoutToggles checkoutToggles;

    @Nullable
    private DigitalKeyStrings digitalKeyStrings;

    @Nullable
    private ResortConfigurationModel.DigitalKeyToggles digitalKeyToggles;

    @Nullable
    private ResortConfigurationModel.DineToggles dineToggles;

    @Nullable
    private ResortConfigurationModel.DTRToggles dtrToggles;

    @Nullable
    private ResortConfigurationModel.FolioToggles folioToggles;

    @Nullable
    private MagicBandReminderString magicBandReminderStrings;

    @Nullable
    private ResortConfigurationModel.MagicBandsToggles magicBandToggles;

    @Nullable
    private ResortConfigurationModel.OlciToggles olciToggles;

    @NotNull
    private final ResortConfigurationRepository resortConfigurationRepository;

    @Nullable
    private ResortConfigurationModel.ResortUIToggles resortUIToggles;

    @Inject
    public ResortConfigurationHelper(@NotNull ResortConfigurationRepository resortConfigurationRepository) {
        Intrinsics.checkNotNullParameter(resortConfigurationRepository, "resortConfigurationRepository");
        this.resortConfigurationRepository = resortConfigurationRepository;
        load();
    }

    private void getResortConfiguration(ResortConfigurationModel model) {
        ResortConfigurationModel.DigitalKeyStrings digitalKey;
        if (model != null) {
            ResortConfigurationModel.ResortToggles toggles = model.getToggles();
            setDigitalKeyToggles(toggles != null ? toggles.getDigitalKey() : null);
            ResortConfigurationModel.ResortToggles toggles2 = model.getToggles();
            setFolioToggles(toggles2 != null ? toggles2.getFolio() : null);
            ResortConfigurationModel.ResortToggles toggles3 = model.getToggles();
            setOlciToggles(toggles3 != null ? toggles3.getOlci() : null);
            ResortConfigurationModel.ResortToggles toggles4 = model.getToggles();
            setResortUIToggles(toggles4 != null ? toggles4.getResort() : null);
            ResortConfigurationModel.ResortToggles toggles5 = model.getToggles();
            setDineToggles(toggles5 != null ? toggles5.getDine() : null);
            ResortConfigurationModel.ResortToggles toggles6 = model.getToggles();
            setDtrToggles(toggles6 != null ? toggles6.getDtrhub() : null);
            ResortConfigurationModel.ResortToggles toggles7 = model.getToggles();
            setCheckoutToggles(toggles7 != null ? toggles7.getCheckout() : null);
            ResortConfigurationModel.ResortToggles toggles8 = model.getToggles();
            setMagicBandToggles(toggles8 != null ? toggles8.getMagicband() : null);
            ResortConfigurationModel.ResortStrings strings = model.getStrings();
            if (strings == null || (digitalKey = strings.getDigitalKey()) == null) {
                return;
            }
            setMagicBandReminderStrings(DigitalKeyStringsKt.toMagicBandReminderString(digitalKey.getMagicBandReminder()));
            setDigitalKeyStrings(new DigitalKeyStrings(DigitalKeyStringsKt.toActivatingString(digitalKey.getActivating()), DigitalKeyStringsKt.toActivationString(digitalKey.getActivation()), DigitalKeyStringsKt.toCommonStrings(digitalKey.getCommons()), DigitalKeyStringsKt.toLocationStrings(digitalKey.getLocation()), DigitalKeyStringsKt.toMultiRoomStrings(digitalKey.getMultiRoom()), DigitalKeyStringsKt.toRegisteringStrings(digitalKey.getRegistering()), DigitalKeyStringsKt.toRegisteredStrings(digitalKey.getRegistered()), DigitalKeyStringsKt.toUnlockStrings(digitalKey.getUnlock()), DigitalKeyStringsKt.toBluetoothStrings(digitalKey.getBluetooth()), DigitalKeyStringsKt.toNearbyDevicesStrings(digitalKey.getNearbyDevices())));
        }
    }

    @Nullable
    public ResortConfigurationModel.CheckoutToggles getCheckoutToggles() {
        return this.checkoutToggles;
    }

    @Nullable
    public DigitalKeyStrings getDigitalKeyStrings() {
        return this.digitalKeyStrings;
    }

    @Nullable
    public ResortConfigurationModel.DigitalKeyToggles getDigitalKeyToggles() {
        return this.digitalKeyToggles;
    }

    @Nullable
    public ResortConfigurationModel.DineToggles getDineToggles() {
        return this.dineToggles;
    }

    @Nullable
    public ResortConfigurationModel.DTRToggles getDtrToggles() {
        return this.dtrToggles;
    }

    @Nullable
    public ResortConfigurationModel.FolioToggles getFolioToggles() {
        return this.folioToggles;
    }

    @Nullable
    public MagicBandReminderString getMagicBandReminderStrings() {
        return this.magicBandReminderStrings;
    }

    @Nullable
    public ResortConfigurationModel.MagicBandsToggles getMagicBandToggles() {
        return this.magicBandToggles;
    }

    @Nullable
    public ResortConfigurationModel.OlciToggles getOlciToggles() {
        return this.olciToggles;
    }

    @Nullable
    public ResortConfigurationModel.ResortUIToggles getResortUIToggles() {
        return this.resortUIToggles;
    }

    public final void load() {
        ResortConfigurationModel resortConfiguration = this.resortConfigurationRepository.getResortConfiguration();
        if (resortConfiguration != null) {
            getResortConfiguration(resortConfiguration);
        }
    }

    public void setCheckoutToggles(@Nullable ResortConfigurationModel.CheckoutToggles checkoutToggles) {
        this.checkoutToggles = checkoutToggles;
    }

    public void setDigitalKeyStrings(@Nullable DigitalKeyStrings digitalKeyStrings) {
        this.digitalKeyStrings = digitalKeyStrings;
    }

    public void setDigitalKeyToggles(@Nullable ResortConfigurationModel.DigitalKeyToggles digitalKeyToggles) {
        this.digitalKeyToggles = digitalKeyToggles;
    }

    public void setDineToggles(@Nullable ResortConfigurationModel.DineToggles dineToggles) {
        this.dineToggles = dineToggles;
    }

    public void setDtrToggles(@Nullable ResortConfigurationModel.DTRToggles dTRToggles) {
        this.dtrToggles = dTRToggles;
    }

    public void setFolioToggles(@Nullable ResortConfigurationModel.FolioToggles folioToggles) {
        this.folioToggles = folioToggles;
    }

    public void setMagicBandReminderStrings(@Nullable MagicBandReminderString magicBandReminderString) {
        this.magicBandReminderStrings = magicBandReminderString;
    }

    public void setMagicBandToggles(@Nullable ResortConfigurationModel.MagicBandsToggles magicBandsToggles) {
        this.magicBandToggles = magicBandsToggles;
    }

    public void setOlciToggles(@Nullable ResortConfigurationModel.OlciToggles olciToggles) {
        this.olciToggles = olciToggles;
    }

    public void setResortUIToggles(@Nullable ResortConfigurationModel.ResortUIToggles resortUIToggles) {
        this.resortUIToggles = resortUIToggles;
    }
}
