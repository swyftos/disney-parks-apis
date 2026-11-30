package com.disney.wdpro.recommender.cms.database.dto.model;

import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001:\u000245B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR*\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\u000bj\u0002`\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0007\"\u0004\b\u0014\u0010\tR\u001a\u0010\u0015\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0007\"\u0004\b\u0017\u0010\tR\u001a\u0010\u0018\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0007\"\u0004\b\u001a\u0010\tR \u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R \u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001e\"\u0004\b$\u0010 R\u001c\u0010%\u001a\u0004\u0018\u00010&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001a\u0010+\u001a\u00020,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001a\u00101\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0007\"\u0004\b3\u0010\t¨\u00066"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/MustDosGroupTypeData;", "", "<init>", "()V", "allTopPicksTitle", "", "getAllTopPicksTitle", "()Ljava/lang/String;", "setAllTopPicksTitle", "(Ljava/lang/String;)V", "groupIcon", "", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MediaFileData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ImageData;", "getGroupIcon", "()Ljava/util/Map;", "setGroupIcon", "(Ljava/util/Map;)V", "groupTitle", "getGroupTitle", "setGroupTitle", "groupTitleAvailable", "getGroupTitleAvailable", "setGroupTitleAvailable", "topPicksIcon", "getTopPicksIcon", "setTopPicksIcon", "entityTypes", "", "getEntityTypes", "()Ljava/util/List;", "setEntityTypes", "(Ljava/util/List;)V", "itemTypes", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MustDosGroupTypeData$ItemType;", "getItemTypes", "setItemTypes", RecommenderConstants.ID, "Lcom/disney/wdpro/recommender/cms/database/dto/model/MustDosGroupTypeData$GroupTypeID;", "getId", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/MustDosGroupTypeData$GroupTypeID;", "setId", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/MustDosGroupTypeData$GroupTypeID;)V", "priority", "", "getPriority", "()I", "setPriority", "(I)V", "topPicksTitle", "getTopPicksTitle", "setTopPicksTitle", "GroupTypeID", "ItemType", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class MustDosGroupTypeData {

    @Nullable
    private GroupTypeID id;
    private int priority;

    @NotNull
    private String allTopPicksTitle = "";

    @NotNull
    private Map<String, MediaFileData> groupIcon = MapsKt.emptyMap();

    @NotNull
    private String groupTitle = "";

    @NotNull
    private String groupTitleAvailable = "";

    @NotNull
    private String topPicksIcon = "";

    @NotNull
    private List<String> entityTypes = CollectionsKt.emptyList();

    @NotNull
    private List<? extends ItemType> itemTypes = CollectionsKt.emptyList();

    @NotNull
    private String topPicksTitle = "";

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/MustDosGroupTypeData$GroupTypeID;", "", "<init>", "(Ljava/lang/String;I)V", "MO_QSR", "ATTR_ENT", "EEC", "TSR", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum GroupTypeID {
        MO_QSR,
        ATTR_ENT,
        EEC,
        TSR;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<GroupTypeID> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b ¨\u0006!"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/MustDosGroupTypeData$ItemType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "NON_STANDARD", "TSR", "TSR_R", "EEC", "EEC_R", "NBI", "QSR", "NDRE", "MO", "MOR", "WUDP", "VQ", "VQR", "EA", "EA_R", "FLEX_EA", "STANDBY", "PP", "RESORT", "AUDIO_TOUR", "PERSONAL_SCHEDULE", "DINE_PACKAGE", "RA", "RECOMMENDED_ACTIVITIES", "GENIE_REMINDER", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum ItemType {
        NON_STANDARD("NON_STANDARD"),
        TSR("TSR"),
        TSR_R("TSR_R"),
        EEC("EEC"),
        EEC_R("EEC_R"),
        NBI("NBI"),
        QSR("QSR"),
        NDRE("NDRE"),
        MO("MO"),
        MOR("MOR"),
        WUDP("WUDP"),
        VQ("VQ"),
        VQR("VQR"),
        EA("EA"),
        EA_R("EA_R"),
        FLEX_EA("FLEX_EA"),
        STANDBY("STANDBY"),
        PP("PP"),
        RESORT("RESORT"),
        AUDIO_TOUR("AUDIO_TOUR"),
        PERSONAL_SCHEDULE("PERSONAL_SCHEDULE"),
        DINE_PACKAGE("DINE_PACKAGE"),
        RA("RA"),
        RECOMMENDED_ACTIVITIES("RECOMMENDED_ACTIVITIES"),
        GENIE_REMINDER("GENIE_REMINDER");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String value;

        ItemType(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries<ItemType> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    @NotNull
    public final String getAllTopPicksTitle() {
        return this.allTopPicksTitle;
    }

    @NotNull
    public final List<String> getEntityTypes() {
        return this.entityTypes;
    }

    @NotNull
    public final Map<String, MediaFileData> getGroupIcon() {
        return this.groupIcon;
    }

    @NotNull
    public final String getGroupTitle() {
        return this.groupTitle;
    }

    @NotNull
    public final String getGroupTitleAvailable() {
        return this.groupTitleAvailable;
    }

    @Nullable
    public final GroupTypeID getId() {
        return this.id;
    }

    @NotNull
    public final List<ItemType> getItemTypes() {
        return this.itemTypes;
    }

    public final int getPriority() {
        return this.priority;
    }

    @NotNull
    public final String getTopPicksIcon() {
        return this.topPicksIcon;
    }

    @NotNull
    public final String getTopPicksTitle() {
        return this.topPicksTitle;
    }

    public final void setAllTopPicksTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.allTopPicksTitle = str;
    }

    public final void setEntityTypes(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.entityTypes = list;
    }

    public final void setGroupIcon(@NotNull Map<String, MediaFileData> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.groupIcon = map;
    }

    public final void setGroupTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.groupTitle = str;
    }

    public final void setGroupTitleAvailable(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.groupTitleAvailable = str;
    }

    public final void setId(@Nullable GroupTypeID groupTypeID) {
        this.id = groupTypeID;
    }

    public final void setItemTypes(@NotNull List<? extends ItemType> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.itemTypes = list;
    }

    public final void setPriority(int i) {
        this.priority = i;
    }

    public final void setTopPicksIcon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.topPicksIcon = str;
    }

    public final void setTopPicksTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.topPicksTitle = str;
    }
}
