package com.disney.wdpro.transportation.car_finder_ui.domain.model;

import com.disney.wdpro.transportation.car_finder_ui.util.AESDecryptionHandler;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0011\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0097\b\u0018\u00002\u00020\u0001:\u00018Bs\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b\u0012\u0006\u0010\f\u001a\u00020\r\u0012 \u0010\u000e\u001a\u001c\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\b\u0018\u00010\u000fj\u0004\u0018\u0001`\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010-\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u0011\u0010.\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\bHÆ\u0003J\t\u0010/\u001a\u00020\rHÆ\u0003J#\u00100\u001a\u001c\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\b\u0018\u00010\u000fj\u0004\u0018\u0001`\u0010HÆ\u0003J\u0085\u0001\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b2\b\b\u0002\u0010\f\u001a\u00020\r2\"\b\u0002\u0010\u000e\u001a\u001c\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\b\u0018\u00010\u000fj\u0004\u0018\u0001`\u0010HÆ\u0001J\u0013\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u000206HÖ\u0001J\t\u00107\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u001c\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR.\u0010\u000e\u001a\u001c\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\b\u0018\u00010\u000fj\u0004\u0018\u0001`\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\"\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030 X\u0096\u000e¢\u0006\u0010\n\u0002\u0010%\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00030 X\u0096\u000e¢\u0006\u0010\n\u0002\u0010%\u001a\u0004\b'\u0010\"\"\u0004\b(\u0010$¨\u00069"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GarageModel;", "", "id", "", "title", "image", "description", "sections", "", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/SectionModel;", "levels", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/LevelModel;", "type", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GarageModel$Type;", "sectionMap", "Ljava/util/HashMap;", "Lcom/disney/wdpro/transportation/car_finder_ui/util/DlrSectionMap;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GarageModel$Type;Ljava/util/HashMap;)V", "getId", "()Ljava/lang/String;", "getTitle", "getImage", "getDescription", "getSections", "()Ljava/util/List;", "getLevels", "getType", "()Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GarageModel$Type;", "getSectionMap", "()Ljava/util/HashMap;", "rowsPicker", "", "getRowsPicker", "()[Ljava/lang/String;", "setRowsPicker", "([Ljava/lang/String;)V", "[Ljava/lang/String;", "levelsPicker", "getLevelsPicker", "setLevelsPicker", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "Type", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public /* data */ class GarageModel {

    @Nullable
    private final String description;

    @NotNull
    private final String id;

    @NotNull
    private final String image;

    @Nullable
    private final List<LevelModel> levels;

    @NotNull
    private String[] levelsPicker;

    @NotNull
    private String[] rowsPicker;

    @Nullable
    private final HashMap<String, List<String>> sectionMap;

    @Nullable
    private final List<SectionModel> sections;

    @NotNull
    private final String title;

    @NotNull
    private final Type type;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GarageModel$Type;", "", "<init>", "(Ljava/lang/String;I)V", "GARAGE", "LOT", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
    public enum Type {
        GARAGE,
        LOT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GarageModel(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable List<? extends SectionModel> list, @Nullable List<? extends LevelModel> list2, @NotNull Type type, @Nullable HashMap<String, List<String>> map) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "title");
        Intrinsics.checkNotNullParameter(str3, "image");
        Intrinsics.checkNotNullParameter(type, "type");
        this.id = str;
        this.title = str2;
        this.image = str3;
        this.description = str4;
        this.sections = list;
        this.levels = list2;
        this.type = type;
        this.sectionMap = map;
        this.rowsPicker = new String[0];
        this.levelsPicker = new String[0];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GarageModel copy$default(GarageModel garageModel, String str, String str2, String str3, String str4, List list, List list2, Type type, HashMap map, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = garageModel.getId();
        }
        if ((i & 2) != 0) {
            str2 = garageModel.getTitle();
        }
        if ((i & 4) != 0) {
            str3 = garageModel.getImage();
        }
        if ((i & 8) != 0) {
            str4 = garageModel.getDescription();
        }
        if ((i & 16) != 0) {
            list = garageModel.getSections();
        }
        if ((i & 32) != 0) {
            list2 = garageModel.getLevels();
        }
        if ((i & 64) != 0) {
            type = garageModel.getType();
        }
        if ((i & AESDecryptionHandler.AUTHENTICATION_TAG_LENGTH) != 0) {
            map = garageModel.getSectionMap();
        }
        Type type2 = type;
        HashMap map2 = map;
        List list3 = list;
        List list4 = list2;
        return garageModel.copy(str, str2, str3, str4, list3, list4, type2, map2);
    }

    @NotNull
    public final String component1() {
        return getId();
    }

    @NotNull
    public final String component2() {
        return getTitle();
    }

    @NotNull
    public final String component3() {
        return getImage();
    }

    @Nullable
    public final String component4() {
        return getDescription();
    }

    @Nullable
    public final List<SectionModel> component5() {
        return getSections();
    }

    @Nullable
    public final List<LevelModel> component6() {
        return getLevels();
    }

    @NotNull
    public final Type component7() {
        return getType();
    }

    @Nullable
    public final HashMap<String, List<String>> component8() {
        return getSectionMap();
    }

    @NotNull
    public final GarageModel copy(@NotNull String id, @NotNull String title, @NotNull String image, @Nullable String description, @Nullable List<? extends SectionModel> sections, @Nullable List<? extends LevelModel> levels, @NotNull Type type, @Nullable HashMap<String, List<String>> sectionMap) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(type, "type");
        return new GarageModel(id, title, image, description, sections, levels, type, sectionMap);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GarageModel)) {
            return false;
        }
        GarageModel garageModel = (GarageModel) other;
        return Intrinsics.areEqual(getId(), garageModel.getId()) && Intrinsics.areEqual(getTitle(), garageModel.getTitle()) && Intrinsics.areEqual(getImage(), garageModel.getImage()) && Intrinsics.areEqual(getDescription(), garageModel.getDescription()) && Intrinsics.areEqual(getSections(), garageModel.getSections()) && Intrinsics.areEqual(getLevels(), garageModel.getLevels()) && getType() == garageModel.getType() && Intrinsics.areEqual(getSectionMap(), garageModel.getSectionMap());
    }

    @Nullable
    public String getDescription() {
        return this.description;
    }

    @NotNull
    public String getId() {
        return this.id;
    }

    @NotNull
    public String getImage() {
        return this.image;
    }

    @Nullable
    public List<LevelModel> getLevels() {
        return this.levels;
    }

    @NotNull
    public String[] getLevelsPicker() {
        return this.levelsPicker;
    }

    @NotNull
    public String[] getRowsPicker() {
        return this.rowsPicker;
    }

    @Nullable
    public HashMap<String, List<String>> getSectionMap() {
        return this.sectionMap;
    }

    @Nullable
    public List<SectionModel> getSections() {
        return this.sections;
    }

    @NotNull
    public String getTitle() {
        return this.title;
    }

    @NotNull
    public Type getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((((((((((getId().hashCode() * 31) + getTitle().hashCode()) * 31) + getImage().hashCode()) * 31) + (getDescription() == null ? 0 : getDescription().hashCode())) * 31) + (getSections() == null ? 0 : getSections().hashCode())) * 31) + (getLevels() == null ? 0 : getLevels().hashCode())) * 31) + getType().hashCode()) * 31) + (getSectionMap() != null ? getSectionMap().hashCode() : 0);
    }

    public void setLevelsPicker(@NotNull String[] strArr) {
        Intrinsics.checkNotNullParameter(strArr, "<set-?>");
        this.levelsPicker = strArr;
    }

    public void setRowsPicker(@NotNull String[] strArr) {
        Intrinsics.checkNotNullParameter(strArr, "<set-?>");
        this.rowsPicker = strArr;
    }

    @NotNull
    public String toString() {
        return "GarageModel(id=" + getId() + ", title=" + getTitle() + ", image=" + getImage() + ", description=" + getDescription() + ", sections=" + getSections() + ", levels=" + getLevels() + ", type=" + getType() + ", sectionMap=" + getSectionMap() + ")";
    }
}
