package com.disney.wdpro.transportation.car_finder_ui.domain.model;

import com.disney.wdpro.transportation.car_finder_ui.util.AESDecryptionHandler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\b\u0097\b\u0018\u00002\u00020\u0001:\u0001=B{\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012 \u0010\u0010\u001a\u001c\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\n\u0018\u00010\u0011j\u0004\u0018\u0001`\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010*\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010\nH\u0016J\b\u0010,\u001a\u00020-H\u0016J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0006HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u00103\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003J\u0011\u00104\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\nHÆ\u0003J\t\u00105\u001a\u00020\u000fHÆ\u0003J#\u00106\u001a\u001c\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\n\u0018\u00010\u0011j\u0004\u0018\u0001`\u0012HÆ\u0003J\u008f\u0001\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\"\b\u0002\u0010\u0010\u001a\u001c\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\n\u0018\u00010\u0011j\u0004\u0018\u0001`\u0012HÆ\u0001J\u0013\u00108\u001a\u00020-2\b\u00109\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010:\u001a\u00020;HÖ\u0001J\t\u0010<\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0016\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u001c\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R.\u0010\u0010\u001a\u001c\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\n\u0018\u00010\u0011j\u0004\u0018\u0001`\u0012X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\"\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00030$X\u0096\u000e¢\u0006\u0010\n\u0002\u0010)\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006>"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkModel;", "", "id", "", "title", "gradientColor", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/Gradient;", "image", "lotImage", "garages", "", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GarageModel;", "sections", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/SectionModel;", "type", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkModel$Type;", "sectionMap", "Ljava/util/HashMap;", "Lcom/disney/wdpro/transportation/car_finder_ui/util/DlrSectionMap;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/Gradient;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkModel$Type;Ljava/util/HashMap;)V", "getId", "()Ljava/lang/String;", "getTitle", "getGradientColor", "()Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/Gradient;", "getImage", "getLotImage", "getGarages", "()Ljava/util/List;", "getSections", "getType", "()Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkModel$Type;", "getSectionMap", "()Ljava/util/HashMap;", "rowsPicker", "", "getRowsPicker", "()[Ljava/lang/String;", "setRowsPicker", "([Ljava/lang/String;)V", "[Ljava/lang/String;", "getGridModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GridModel;", "isDLR", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "Type", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
@SourceDebugExtension({"SMAP\nParkModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParkModel.kt\ncom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,90:1\n1563#2:91\n1634#2,3:92\n*S KotlinDebug\n*F\n+ 1 ParkModel.kt\ncom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkModel\n*L\n21#1:91\n21#1:92,3\n*E\n"})
public /* data */ class ParkModel {

    @Nullable
    private final List<GarageModel> garages;

    @NotNull
    private final Gradient gradientColor;

    @NotNull
    private final String id;

    @NotNull
    private final String image;

    @Nullable
    private final String lotImage;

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

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkModel$Type;", "", "<init>", "(Ljava/lang/String;I)V", "THREE_TIER_PARK", "TWO_TIER_PARK", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
    public enum Type {
        THREE_TIER_PARK,
        TWO_TIER_PARK;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ParkModel(@NotNull String str, @NotNull String str2, @NotNull Gradient gradient, @NotNull String str3, @Nullable String str4, @Nullable List<? extends GarageModel> list, @Nullable List<? extends SectionModel> list2, @NotNull Type type, @Nullable HashMap<String, List<String>> map) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "title");
        Intrinsics.checkNotNullParameter(gradient, "gradientColor");
        Intrinsics.checkNotNullParameter(str3, "image");
        Intrinsics.checkNotNullParameter(type, "type");
        this.id = str;
        this.title = str2;
        this.gradientColor = gradient;
        this.image = str3;
        this.lotImage = str4;
        this.garages = list;
        this.sections = list2;
        this.type = type;
        this.sectionMap = map;
        this.rowsPicker = new String[0];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ParkModel copy$default(ParkModel parkModel, String str, String str2, Gradient gradient, String str3, String str4, List list, List list2, Type type, HashMap map, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = parkModel.getId();
        }
        if ((i & 2) != 0) {
            str2 = parkModel.getTitle();
        }
        if ((i & 4) != 0) {
            gradient = parkModel.getGradientColor();
        }
        if ((i & 8) != 0) {
            str3 = parkModel.getImage();
        }
        if ((i & 16) != 0) {
            str4 = parkModel.getLotImage();
        }
        if ((i & 32) != 0) {
            list = parkModel.getGarages();
        }
        if ((i & 64) != 0) {
            list2 = parkModel.getSections();
        }
        if ((i & AESDecryptionHandler.AUTHENTICATION_TAG_LENGTH) != 0) {
            type = parkModel.getType();
        }
        if ((i & 256) != 0) {
            map = parkModel.getSectionMap();
        }
        Type type2 = type;
        HashMap map2 = map;
        List list3 = list;
        List list4 = list2;
        String str5 = str4;
        Gradient gradient2 = gradient;
        return parkModel.copy(str, str2, gradient2, str3, str5, list3, list4, type2, map2);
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
    public final Gradient component3() {
        return getGradientColor();
    }

    @NotNull
    public final String component4() {
        return getImage();
    }

    @Nullable
    public final String component5() {
        return getLotImage();
    }

    @Nullable
    public final List<GarageModel> component6() {
        return getGarages();
    }

    @Nullable
    public final List<SectionModel> component7() {
        return getSections();
    }

    @NotNull
    public final Type component8() {
        return getType();
    }

    @Nullable
    public final HashMap<String, List<String>> component9() {
        return getSectionMap();
    }

    @NotNull
    public final ParkModel copy(@NotNull String id, @NotNull String title, @NotNull Gradient gradientColor, @NotNull String image, @Nullable String lotImage, @Nullable List<? extends GarageModel> garages, @Nullable List<? extends SectionModel> sections, @NotNull Type type, @Nullable HashMap<String, List<String>> sectionMap) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(gradientColor, "gradientColor");
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(type, "type");
        return new ParkModel(id, title, gradientColor, image, lotImage, garages, sections, type, sectionMap);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParkModel)) {
            return false;
        }
        ParkModel parkModel = (ParkModel) other;
        return Intrinsics.areEqual(getId(), parkModel.getId()) && Intrinsics.areEqual(getTitle(), parkModel.getTitle()) && Intrinsics.areEqual(getGradientColor(), parkModel.getGradientColor()) && Intrinsics.areEqual(getImage(), parkModel.getImage()) && Intrinsics.areEqual(getLotImage(), parkModel.getLotImage()) && Intrinsics.areEqual(getGarages(), parkModel.getGarages()) && Intrinsics.areEqual(getSections(), parkModel.getSections()) && getType() == parkModel.getType() && Intrinsics.areEqual(getSectionMap(), parkModel.getSectionMap());
    }

    @Nullable
    public List<GarageModel> getGarages() {
        return this.garages;
    }

    @NotNull
    public Gradient getGradientColor() {
        return this.gradientColor;
    }

    @Nullable
    public List<GridModel> getGridModel() {
        List<GarageModel> garages = getGarages();
        if (garages == null) {
            return null;
        }
        List<GarageModel> list = garages;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (GarageModel garageModel : list) {
            arrayList.add(new GridModel(garageModel.getId(), garageModel.getTitle(), garageModel.getImage(), null, GridType.GARAGE, 8, null));
        }
        return arrayList;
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
    public String getLotImage() {
        return this.lotImage;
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
        return (((((((((((((((getId().hashCode() * 31) + getTitle().hashCode()) * 31) + getGradientColor().hashCode()) * 31) + getImage().hashCode()) * 31) + (getLotImage() == null ? 0 : getLotImage().hashCode())) * 31) + (getGarages() == null ? 0 : getGarages().hashCode())) * 31) + (getSections() == null ? 0 : getSections().hashCode())) * 31) + getType().hashCode()) * 31) + (getSectionMap() != null ? getSectionMap().hashCode() : 0);
    }

    public boolean isDLR() {
        List<GarageModel> garages;
        GarageModel garageModel;
        HashMap<String, List<String>> sectionMap;
        HashMap<String, List<String>> sectionMap2 = getSectionMap();
        return (sectionMap2 != null && (sectionMap2.isEmpty() ^ true)) || !(getGarages() == null || (garages = getGarages()) == null || (garageModel = (GarageModel) CollectionsKt.firstOrNull(garages)) == null || (sectionMap = garageModel.getSectionMap()) == null || !(sectionMap.isEmpty() ^ true));
    }

    public void setRowsPicker(@NotNull String[] strArr) {
        Intrinsics.checkNotNullParameter(strArr, "<set-?>");
        this.rowsPicker = strArr;
    }

    @NotNull
    public String toString() {
        return "ParkModel(id=" + getId() + ", title=" + getTitle() + ", gradientColor=" + getGradientColor() + ", image=" + getImage() + ", lotImage=" + getLotImage() + ", garages=" + getGarages() + ", sections=" + getSections() + ", type=" + getType() + ", sectionMap=" + getSectionMap() + ")";
    }
}
