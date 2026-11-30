package com.disney.wdpro.transportation.car_finder_ui.data.model;

import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import com.disney.wdpro.transportation.car_finder_ui.util.AESDecryptionHandler;
import com.disney.wdpro.transportation.car_finder_ui.util.ValidationUtilsKt;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010!\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010\u0003H\u0016J\u0010\u0010#\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\u0003H\u0016J\u0010\u0010%\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\u0003H\u0016J\b\u0010&\u001a\u00020'H\u0016J\b\u0010(\u001a\u00020)H\u0016J\b\u0010*\u001a\u00020'H\u0012J\b\u0010+\u001a\u00020'H\u0012J\b\u0010,\u001a\u00020'H\u0012J\b\u0010-\u001a\u00020'H\u0012J\b\u0010.\u001a\u00020'H\u0012J\b\u0010/\u001a\u00020'H\u0012J\u0011\u00100\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003HÆ\u0003J\u0011\u00101\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003HÆ\u0003J\u0011\u00102\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003HÆ\u0003J\u0011\u00103\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u0099\u0001\u0010:\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001J\u0013\u0010;\u001a\u00020)2\b\u0010<\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010=\u001a\u00020>HÖ\u0001J\t\u0010?\u001a\u00020\tHÖ\u0001R\u001c\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u001c\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\n\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\r\u001a\u0004\u0018\u00010\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u0006@"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/data/model/ParkDataModel;", "", "garages", "", "lots", "levels", "sections", "Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Section;", "gradientColor", "", "id", "image", "Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Image;", "lotImage", "name", "title", "Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Text;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Image;Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Image;Ljava/lang/String;Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Text;)V", "getGarages", "()Ljava/util/List;", "getLots", "getLevels", "getSections", "getGradientColor", "()Ljava/lang/String;", "getId", "getImage", "()Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Image;", "getLotImage", "getName", "getTitle", "()Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Text;", "garagesModel", "Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Garage;", "lotsModel", "Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Lot;", "levelsModel", "checkNotNullInformation", "", "isDLR", "", "checkWDW", "checkDLR", "checkBasicInformation", "checkMagicKingdom", "checkPark", "checkLevels", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "", "toString", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nParkDataModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParkDataModel.kt\ncom/disney/wdpro/transportation/car_finder_ui/data/model/ParkDataModel\n+ 2 TransformationUtils.kt\ncom/disney/wdpro/transportation/car_finder_ui/util/TransformationUtilsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,146:1\n68#2,2:147\n68#2,2:149\n68#2,2:151\n1740#3,3:153\n1869#3,2:156\n1740#3,3:158\n1869#3,2:161\n1869#3:163\n1869#3:164\n1869#3,2:165\n1870#3:167\n1870#3:168\n1869#3:169\n1869#3,2:170\n1870#3:172\n1869#3:173\n1869#3,2:174\n1870#3:176\n*S KotlinDebug\n*F\n+ 1 ParkDataModel.kt\ncom/disney/wdpro/transportation/car_finder_ui/data/model/ParkDataModel\n*L\n22#1:147,2\n23#1:149,2\n24#1:151,2\n37#1:153,3\n43#1:156,2\n53#1:158,3\n57#1:161,2\n74#1:163\n76#1:164\n78#1:165,2\n76#1:167\n74#1:168\n87#1:169\n93#1:170,2\n87#1:172\n101#1:173\n103#1:174,2\n101#1:176\n*E\n"})
public /* data */ class ParkDataModel {

    @Nullable
    private final List<Object> garages;

    @Nullable
    private final String gradientColor;

    @Nullable
    private final String id;

    @Nullable
    private final Image image;

    @Nullable
    private final List<Object> levels;

    @Nullable
    private final Image lotImage;

    @Nullable
    private final List<Object> lots;

    @Nullable
    private final String name;

    @Nullable
    private final List<Section> sections;

    @Nullable
    private final Text title;

    public ParkDataModel() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    private void checkBasicInformation() {
        ValidationUtilsKt.checkNotNull(getGradientColor());
        ValidationUtilsKt.checkNotNull(getId());
        ValidationUtilsKt.checkNotNullValues(getImage());
        ValidationUtilsKt.checkNotNull(getName());
        ValidationUtilsKt.checkNotNull(getTitle());
        ValidationUtilsKt.checkNotNullValues(getTitle());
    }

    private void checkDLR() {
        List<Section> sections;
        List<Section> sections2;
        List<Object> lots;
        List<Object> garages;
        List<Object> levels = getLevels();
        boolean z = false;
        boolean z2 = (levels == null || levels.isEmpty() || ((lots = getLots()) != null && !lots.isEmpty()) || ((garages = getGarages()) != null && !garages.isEmpty())) ? false : true;
        List<Section> sections3 = getSections();
        if (sections3 != null && !sections3.isEmpty() && (sections2 = getSections()) != null) {
            List<Section> list = sections2;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = true;
                        break;
                    }
                    List<String> rows = ((Section) it.next()).getRows();
                    if (rows != null && !rows.isEmpty()) {
                        break;
                    }
                }
            } else {
                z = true;
                break;
            }
        }
        if (z2) {
            checkLevels();
        } else {
            if (!z || (sections = getSections()) == null) {
                return;
            }
            Iterator<T> it2 = sections.iterator();
            while (it2.hasNext()) {
                ValidationUtilsKt.checkNotNullValues((Section) it2.next(), "rows", "title");
            }
        }
    }

    private void checkLevels() {
        ValidationUtilsKt.checkNotNull(getLevels());
        List<Lot> listLevelsModel = levelsModel();
        if (listLevelsModel != null) {
            for (Lot lot : listLevelsModel) {
                ValidationUtilsKt.checkNotNullValues(lot, "description", "lotImage");
                List<Section> sections = lot.getSections();
                if (sections != null) {
                    Iterator<T> it = sections.iterator();
                    while (it.hasNext()) {
                        ValidationUtilsKt.checkNotNullValues((Section) it.next(), "rows", "title");
                    }
                }
            }
        }
    }

    private void checkMagicKingdom() {
        checkPark();
        ValidationUtilsKt.checkNotNull(getGarages());
        List<Garage> listGaragesModel = garagesModel();
        if (listGaragesModel != null) {
            for (Garage garage : listGaragesModel) {
                ValidationUtilsKt.checkNotNullValues(garage, "lotImage");
                List<Level> levels = garage.getLevels();
                if (levels != null) {
                    for (Level level : levels) {
                        ValidationUtilsKt.checkNotNullValues(level);
                        List<Section> sections = level.getSections();
                        if (sections != null) {
                            Iterator<T> it = sections.iterator();
                            while (it.hasNext()) {
                                ValidationUtilsKt.checkNotNullValues((Section) it.next(), "aisles", "sections");
                            }
                        }
                    }
                }
            }
        }
    }

    private void checkPark() {
        ValidationUtilsKt.checkNotNull(getLots());
        List<Lot> listLotsModel = lotsModel();
        if (listLotsModel != null) {
            for (Lot lot : listLotsModel) {
                ValidationUtilsKt.checkNotNull(lot.getId());
                ValidationUtilsKt.checkNotNull(lot.getImage());
                ValidationUtilsKt.checkNotNullValues(lot.getImage());
                ValidationUtilsKt.checkNotNull(lot.getSections());
                ValidationUtilsKt.checkNotNull(lot.getTitle());
                List<Section> sections = lot.getSections();
                if (sections != null) {
                    Iterator<T> it = sections.iterator();
                    while (it.hasNext()) {
                        ValidationUtilsKt.checkNotNullValues((Section) it.next(), "aisles", "sections");
                    }
                }
            }
        }
    }

    private void checkWDW() {
        List<Object> garages;
        List<Section> sections = getSections();
        boolean z = sections == null || sections.isEmpty();
        List<Object> lots = getLots();
        boolean z2 = (lots == null || lots.isEmpty() || (garages = getGarages()) == null || garages.isEmpty()) ? false : true;
        if (z) {
            if (z2) {
                checkMagicKingdom();
                return;
            } else {
                checkPark();
                return;
            }
        }
        List<Section> sections2 = getSections();
        if (sections2 != null) {
            Iterator<T> it = sections2.iterator();
            while (it.hasNext()) {
                ValidationUtilsKt.checkNotNullValues((Section) it.next(), "aisles", "sections");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ParkDataModel copy$default(ParkDataModel parkDataModel, List list, List list2, List list3, List list4, String str, String str2, Image image, Image image2, String str3, Text text, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            list = parkDataModel.getGarages();
        }
        if ((i & 2) != 0) {
            list2 = parkDataModel.getLots();
        }
        if ((i & 4) != 0) {
            list3 = parkDataModel.getLevels();
        }
        if ((i & 8) != 0) {
            list4 = parkDataModel.getSections();
        }
        if ((i & 16) != 0) {
            str = parkDataModel.getGradientColor();
        }
        if ((i & 32) != 0) {
            str2 = parkDataModel.getId();
        }
        if ((i & 64) != 0) {
            image = parkDataModel.getImage();
        }
        if ((i & AESDecryptionHandler.AUTHENTICATION_TAG_LENGTH) != 0) {
            image2 = parkDataModel.getLotImage();
        }
        if ((i & 256) != 0) {
            str3 = parkDataModel.getName();
        }
        if ((i & 512) != 0) {
            text = parkDataModel.getTitle();
        }
        String str4 = str3;
        Text text2 = text;
        Image image3 = image;
        Image image4 = image2;
        String str5 = str;
        String str6 = str2;
        return parkDataModel.copy(list, list2, list3, list4, str5, str6, image3, image4, str4, text2);
    }

    public void checkNotNullInformation() {
        checkBasicInformation();
        if (isDLR()) {
            checkDLR();
        } else {
            checkWDW();
        }
    }

    @Nullable
    public final List<Object> component1() {
        return getGarages();
    }

    @Nullable
    public final Text component10() {
        return getTitle();
    }

    @Nullable
    public final List<Object> component2() {
        return getLots();
    }

    @Nullable
    public final List<Object> component3() {
        return getLevels();
    }

    @Nullable
    public final List<Section> component4() {
        return getSections();
    }

    @Nullable
    public final String component5() {
        return getGradientColor();
    }

    @Nullable
    public final String component6() {
        return getId();
    }

    @Nullable
    public final Image component7() {
        return getImage();
    }

    @Nullable
    public final Image component8() {
        return getLotImage();
    }

    @Nullable
    public final String component9() {
        return getName();
    }

    @NotNull
    public final ParkDataModel copy(@Nullable List<? extends Object> garages, @Nullable List<? extends Object> lots, @Nullable List<? extends Object> levels, @Nullable List<? extends Section> sections, @Nullable String gradientColor, @Nullable String id, @Nullable Image image, @Nullable Image lotImage, @Nullable String name, @Nullable Text title) {
        return new ParkDataModel(garages, lots, levels, sections, gradientColor, id, image, lotImage, name, title);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParkDataModel)) {
            return false;
        }
        ParkDataModel parkDataModel = (ParkDataModel) other;
        return Intrinsics.areEqual(getGarages(), parkDataModel.getGarages()) && Intrinsics.areEqual(getLots(), parkDataModel.getLots()) && Intrinsics.areEqual(getLevels(), parkDataModel.getLevels()) && Intrinsics.areEqual(getSections(), parkDataModel.getSections()) && Intrinsics.areEqual(getGradientColor(), parkDataModel.getGradientColor()) && Intrinsics.areEqual(getId(), parkDataModel.getId()) && Intrinsics.areEqual(getImage(), parkDataModel.getImage()) && Intrinsics.areEqual(getLotImage(), parkDataModel.getLotImage()) && Intrinsics.areEqual(getName(), parkDataModel.getName()) && Intrinsics.areEqual(getTitle(), parkDataModel.getTitle());
    }

    @Nullable
    public List<Garage> garagesModel() {
        List<Object> garages = getGarages();
        if (garages == null) {
            return null;
        }
        return (List) GsonInstrumentation.fromJson(new Gson(), GsonInstrumentation.toJson(new Gson(), garages), new TypeToken<List<? extends Garage>>() { // from class: com.disney.wdpro.transportation.car_finder_ui.data.model.ParkDataModel$garagesModel$$inlined$toModel$1
        }.getType());
    }

    @Nullable
    public List<Object> getGarages() {
        return this.garages;
    }

    @Nullable
    public String getGradientColor() {
        return this.gradientColor;
    }

    @Nullable
    public String getId() {
        return this.id;
    }

    @Nullable
    public Image getImage() {
        return this.image;
    }

    @Nullable
    public List<Object> getLevels() {
        return this.levels;
    }

    @Nullable
    public Image getLotImage() {
        return this.lotImage;
    }

    @Nullable
    public List<Object> getLots() {
        return this.lots;
    }

    @Nullable
    public String getName() {
        return this.name;
    }

    @Nullable
    public List<Section> getSections() {
        return this.sections;
    }

    @Nullable
    public Text getTitle() {
        return this.title;
    }

    public int hashCode() {
        return ((((((((((((((((((getGarages() == null ? 0 : getGarages().hashCode()) * 31) + (getLots() == null ? 0 : getLots().hashCode())) * 31) + (getLevels() == null ? 0 : getLevels().hashCode())) * 31) + (getSections() == null ? 0 : getSections().hashCode())) * 31) + (getGradientColor() == null ? 0 : getGradientColor().hashCode())) * 31) + (getId() == null ? 0 : getId().hashCode())) * 31) + (getImage() == null ? 0 : getImage().hashCode())) * 31) + (getLotImage() == null ? 0 : getLotImage().hashCode())) * 31) + (getName() == null ? 0 : getName().hashCode())) * 31) + (getTitle() != null ? getTitle().hashCode() : 0);
    }

    public boolean isDLR() {
        List<Section> sections;
        List<Object> lots;
        List<Object> garages;
        List<Object> levels = getLevels();
        if (levels != null && !levels.isEmpty() && (((lots = getLots()) == null || lots.isEmpty()) && ((garages = getGarages()) == null || garages.isEmpty()))) {
            return true;
        }
        List<Section> sections2 = getSections();
        if (sections2 == null || sections2.isEmpty() || (sections = getSections()) == null) {
            return false;
        }
        List<Section> list = sections;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            List<String> rows = ((Section) it.next()).getRows();
            if (rows != null && !rows.isEmpty()) {
                return false;
            }
        }
        return true;
    }

    @Nullable
    public List<Lot> levelsModel() {
        List<Object> levels = getLevels();
        if (levels == null) {
            return null;
        }
        return (List) GsonInstrumentation.fromJson(new Gson(), GsonInstrumentation.toJson(new Gson(), levels), new TypeToken<List<? extends Lot>>() { // from class: com.disney.wdpro.transportation.car_finder_ui.data.model.ParkDataModel$levelsModel$$inlined$toModel$1
        }.getType());
    }

    @Nullable
    public List<Lot> lotsModel() {
        List<Object> lots = getLots();
        if (lots == null) {
            return null;
        }
        return (List) GsonInstrumentation.fromJson(new Gson(), GsonInstrumentation.toJson(new Gson(), lots), new TypeToken<List<? extends Lot>>() { // from class: com.disney.wdpro.transportation.car_finder_ui.data.model.ParkDataModel$lotsModel$$inlined$toModel$1
        }.getType());
    }

    @NotNull
    public String toString() {
        return "ParkDataModel(garages=" + getGarages() + ", lots=" + getLots() + ", levels=" + getLevels() + ", sections=" + getSections() + ", gradientColor=" + getGradientColor() + ", id=" + getId() + ", image=" + getImage() + ", lotImage=" + getLotImage() + ", name=" + getName() + ", title=" + getTitle() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ParkDataModel(@Nullable List<? extends Object> list, @Nullable List<? extends Object> list2, @Nullable List<? extends Object> list3, @Nullable List<? extends Section> list4, @Nullable String str, @Nullable String str2, @Nullable Image image, @Nullable Image image2, @Nullable String str3, @Nullable Text text) {
        this.garages = list;
        this.lots = list2;
        this.levels = list3;
        this.sections = list4;
        this.gradientColor = str;
        this.id = str2;
        this.image = image;
        this.lotImage = image2;
        this.name = str3;
        this.title = text;
    }

    public /* synthetic */ ParkDataModel(List list, List list2, List list3, List list4, String str, String str2, Image image, Image image2, String str3, Text text, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : list2, (i & 4) != 0 ? null : list3, (i & 8) != 0 ? null : list4, (i & 16) != 0 ? null : str, (i & 32) != 0 ? null : str2, (i & 64) != 0 ? null : image, (i & AESDecryptionHandler.AUTHENTICATION_TAG_LENGTH) != 0 ? null : image2, (i & 256) != 0 ? null : str3, (i & 512) != 0 ? null : text);
    }
}
