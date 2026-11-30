package com.disney.wdpro.ticketcommerce.mvp.models;

import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.KThemeParkInformation;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/mvp/models/KThemeParkData;", "Ljava/io/Serializable;", "name", "", "facilityId", "startingFromPrice", "imageURL", "sortOrder", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getFacilityId", "getStartingFromPrice", "getImageURL", "getSortOrder", "Companion", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class KThemeParkData implements Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private final String facilityId;

    @Nullable
    private final String imageURL;

    @Nullable
    private final String name;

    @Nullable
    private final String sortOrder;

    @Nullable
    private final String startingFromPrice;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0010\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0005¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/mvp/models/KThemeParkData$Companion;", "", "<init>", "()V", "buildThemeParkData", "", "Lcom/disney/wdpro/ticketcommerce/mvp/models/KThemeParkData;", "themeParkInformationList", "Lcom/disney/wdpro/ticketsandpasses/service/model/lexvas/sales/products/KThemeParkInformation;", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nKThemeParkData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KThemeParkData.kt\ncom/disney/wdpro/ticketcommerce/mvp/models/KThemeParkData$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,37:1\n1869#2,2:38\n*S KotlinDebug\n*F\n+ 1 KThemeParkData.kt\ncom/disney/wdpro/ticketcommerce/mvp/models/KThemeParkData$Companion\n*L\n23#1:38,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final List<KThemeParkData> buildThemeParkData(@Nullable List<KThemeParkInformation> themeParkInformationList) {
            ArrayList arrayList = new ArrayList();
            if (themeParkInformationList != null) {
                for (KThemeParkInformation kThemeParkInformation : themeParkInformationList) {
                    String sortOrder = null;
                    String name = kThemeParkInformation != null ? kThemeParkInformation.getName() : null;
                    String facilityId = kThemeParkInformation != null ? kThemeParkInformation.getFacilityId() : null;
                    String startingFromPrice = kThemeParkInformation != null ? kThemeParkInformation.getStartingFromPrice() : null;
                    String imageURL = kThemeParkInformation != null ? kThemeParkInformation.getImageURL() : null;
                    if (kThemeParkInformation != null) {
                        sortOrder = kThemeParkInformation.getSortOrder();
                    }
                    arrayList.add(new KThemeParkData(name, facilityId, startingFromPrice, imageURL, sortOrder));
                }
            }
            return arrayList;
        }

        private Companion() {
        }
    }

    public KThemeParkData() {
        this(null, null, null, null, null, 31, null);
    }

    @Nullable
    public final String getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    public final String getImageURL() {
        return this.imageURL;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getSortOrder() {
        return this.sortOrder;
    }

    @Nullable
    public final String getStartingFromPrice() {
        return this.startingFromPrice;
    }

    public KThemeParkData(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        this.name = str;
        this.facilityId = str2;
        this.startingFromPrice = str3;
        this.imageURL = str4;
        this.sortOrder = str5;
    }

    public /* synthetic */ KThemeParkData(String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5);
    }
}
