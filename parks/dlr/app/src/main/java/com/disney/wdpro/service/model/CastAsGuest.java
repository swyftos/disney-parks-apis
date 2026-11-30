package com.disney.wdpro.service.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 I2\u00020\u0001:\u0001IB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001c\u0010\"\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\tR\u001a\u0010%\u001a\u00020&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010'\"\u0004\b(\u0010)R\u001a\u0010*\u001a\u00020&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010'\"\u0004\b+\u0010)R\u001c\u0010,\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0007\"\u0004\b.\u0010\tR\u001c\u0010/\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u0007\"\u0004\b1\u0010\tR\u001c\u00102\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u0007\"\u0004\b4\u0010\tR\u001c\u00105\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u0007\"\u0004\b7\u0010\tR\"\u00108\u001a\n\u0012\u0004\u0012\u00020:\u0018\u000109X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u001c\u0010?\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\u0007\"\u0004\bA\u0010\tR\u001c\u0010B\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010\u0007\"\u0004\bD\u0010\tR\u0013\u0010E\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\bF\u0010\u0007R\u0017\u0010G\u001a\b\u0012\u0004\u0012\u00020:098F¢\u0006\u0006\u001a\u0004\bH\u0010<¨\u0006J"}, d2 = {"Lcom/disney/wdpro/service/model/CastAsGuest;", "Ljava/io/Serializable;", "<init>", "()V", "primaryFirstName", "", "getPrimaryFirstName", "()Ljava/lang/String;", "setPrimaryFirstName", "(Ljava/lang/String;)V", "primaryLastName", "getPrimaryLastName", "setPrimaryLastName", "secondaryFirstName", "getSecondaryFirstName", "setSecondaryFirstName", "secondaryLastName", "getSecondaryLastName", "setSecondaryLastName", "primaryXbandId", "getPrimaryXbandId", "setPrimaryXbandId", "secondaryXbandId", "getSecondaryXbandId", "setSecondaryXbandId", "spouseVisualId", "getSpouseVisualId", "setSpouseVisualId", "atsGuestId", "getAtsGuestId", "setAtsGuestId", "secondaryAvatarUrl", "getSecondaryAvatarUrl", "setSecondaryAvatarUrl", "secondaryXid", "getSecondaryXid", "setSecondaryXid", "isSpousePassStatus", "", "()Z", "setSpousePassStatus", "(Z)V", "isAssignStatus", "setAssignStatus", "visualId", "getVisualId", "setVisualId", "pernr", "getPernr", "setPernr", "wdproAvatarId", "getWdproAvatarId", "setWdproAvatarId", "mepLastName", "getMepLastName", "setMepLastName", "castGuestPasses", "", "Lcom/disney/wdpro/service/model/CastGuestPass;", "getCastGuestPasses", "()Ljava/util/List;", "setCastGuestPasses", "(Ljava/util/List;)V", "guestType", "getGuestType", "setGuestType", "atsCode", "getAtsCode", "setAtsCode", "formattedVisualId", "getFormattedVisualId", "filteredGuestPasses", "getFilteredGuestPasses", "Companion", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCastAsGuest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CastAsGuest.kt\ncom/disney/wdpro/service/model/CastAsGuest\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,48:1\n774#2:49\n865#2,2:50\n*S KotlinDebug\n*F\n+ 1 CastAsGuest.kt\ncom/disney/wdpro/service/model/CastAsGuest\n*L\n41#1:49\n41#1:50,2\n*E\n"})
public final class CastAsGuest implements Serializable {

    @NotNull
    public static final String GUEST_TYPE_CAST = "cast";

    @NotNull
    public static final String GUEST_TYPE_PARTNER = "partner";

    @NotNull
    private static final String REGEX_SPACES_AND_DASHES = "[-\\s]";

    @Nullable
    private String atsCode;

    @Nullable
    private String atsGuestId;

    @Nullable
    private List<CastGuestPass> castGuestPasses;

    @Nullable
    private String guestType;
    private boolean isAssignStatus;
    private boolean isSpousePassStatus;

    @Nullable
    private String mepLastName;

    @Nullable
    private String pernr;

    @Nullable
    private String primaryFirstName;

    @Nullable
    private String primaryLastName;

    @Nullable
    private String primaryXbandId;

    @Nullable
    private String secondaryAvatarUrl;

    @Nullable
    private String secondaryFirstName;

    @Nullable
    private String secondaryLastName;

    @Nullable
    private String secondaryXbandId;

    @Nullable
    private String secondaryXid;

    @Nullable
    private String spouseVisualId;

    @Nullable
    private String visualId;

    @Nullable
    private String wdproAvatarId;

    @Nullable
    public final String getAtsCode() {
        return this.atsCode;
    }

    @Nullable
    public final String getAtsGuestId() {
        return this.atsGuestId;
    }

    @Nullable
    public final List<CastGuestPass> getCastGuestPasses() {
        return this.castGuestPasses;
    }

    @NotNull
    public final List<CastGuestPass> getFilteredGuestPasses() {
        List<CastGuestPass> list = this.castGuestPasses;
        Intrinsics.checkNotNull(list);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            String mepSerialNo = ((CastGuestPass) obj).getMepSerialNo();
            if (!(mepSerialNo == null || mepSerialNo.length() == 0)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Nullable
    public final String getFormattedVisualId() {
        String strReplace;
        String str = this.visualId;
        if (str == null || (strReplace = new Regex(REGEX_SPACES_AND_DASHES).replace(str, "")) == null) {
            return null;
        }
        String upperCase = strReplace.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    @Nullable
    public final String getGuestType() {
        return this.guestType;
    }

    @Nullable
    public final String getMepLastName() {
        return this.mepLastName;
    }

    @Nullable
    public final String getPernr() {
        return this.pernr;
    }

    @Nullable
    public final String getPrimaryFirstName() {
        return this.primaryFirstName;
    }

    @Nullable
    public final String getPrimaryLastName() {
        return this.primaryLastName;
    }

    @Nullable
    public final String getPrimaryXbandId() {
        return this.primaryXbandId;
    }

    @Nullable
    public final String getSecondaryAvatarUrl() {
        return this.secondaryAvatarUrl;
    }

    @Nullable
    public final String getSecondaryFirstName() {
        return this.secondaryFirstName;
    }

    @Nullable
    public final String getSecondaryLastName() {
        return this.secondaryLastName;
    }

    @Nullable
    public final String getSecondaryXbandId() {
        return this.secondaryXbandId;
    }

    @Nullable
    public final String getSecondaryXid() {
        return this.secondaryXid;
    }

    @Nullable
    public final String getSpouseVisualId() {
        return this.spouseVisualId;
    }

    @Nullable
    public final String getVisualId() {
        return this.visualId;
    }

    @Nullable
    public final String getWdproAvatarId() {
        return this.wdproAvatarId;
    }

    /* JADX INFO: renamed from: isAssignStatus, reason: from getter */
    public final boolean getIsAssignStatus() {
        return this.isAssignStatus;
    }

    /* JADX INFO: renamed from: isSpousePassStatus, reason: from getter */
    public final boolean getIsSpousePassStatus() {
        return this.isSpousePassStatus;
    }

    public final void setAssignStatus(boolean z) {
        this.isAssignStatus = z;
    }

    public final void setAtsCode(@Nullable String str) {
        this.atsCode = str;
    }

    public final void setAtsGuestId(@Nullable String str) {
        this.atsGuestId = str;
    }

    public final void setCastGuestPasses(@Nullable List<CastGuestPass> list) {
        this.castGuestPasses = list;
    }

    public final void setGuestType(@Nullable String str) {
        this.guestType = str;
    }

    public final void setMepLastName(@Nullable String str) {
        this.mepLastName = str;
    }

    public final void setPernr(@Nullable String str) {
        this.pernr = str;
    }

    public final void setPrimaryFirstName(@Nullable String str) {
        this.primaryFirstName = str;
    }

    public final void setPrimaryLastName(@Nullable String str) {
        this.primaryLastName = str;
    }

    public final void setPrimaryXbandId(@Nullable String str) {
        this.primaryXbandId = str;
    }

    public final void setSecondaryAvatarUrl(@Nullable String str) {
        this.secondaryAvatarUrl = str;
    }

    public final void setSecondaryFirstName(@Nullable String str) {
        this.secondaryFirstName = str;
    }

    public final void setSecondaryLastName(@Nullable String str) {
        this.secondaryLastName = str;
    }

    public final void setSecondaryXbandId(@Nullable String str) {
        this.secondaryXbandId = str;
    }

    public final void setSecondaryXid(@Nullable String str) {
        this.secondaryXid = str;
    }

    public final void setSpousePassStatus(boolean z) {
        this.isSpousePassStatus = z;
    }

    public final void setSpouseVisualId(@Nullable String str) {
        this.spouseVisualId = str;
    }

    public final void setVisualId(@Nullable String str) {
        this.visualId = str;
    }

    public final void setWdproAvatarId(@Nullable String str) {
        this.wdproAvatarId = str;
    }
}
