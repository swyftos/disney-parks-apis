package com.go.disney.disneycruise.home;

import androidx.annotation.Keep;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.widget.adapter.ViewType;
import com.google.gson.JsonElement;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: HomeScreenContent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001:\u0006,-./01BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u000eHÆ\u0003JU\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020+HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u00062"}, d2 = {"Lcom/go/disney/disneycruise/home/HomeScreenContent;", "Ljava/io/Serializable;", "bookables", "Lcom/go/disney/disneycruise/home/HomeScreenContent$Bookables;", "virtualQueues", "", "Lcom/go/disney/disneycruise/home/HomeScreenContent$VirtualQueue;", "musterDrill", "Lcom/go/disney/disneycruise/home/HomeScreenContent$MusterDrillContent;", "recentTransactions", "Lcom/go/disney/disneycruise/home/HomeScreenContent$RecentTransactionsModel;", "disneyUnchartedAdventure", "Lcom/go/disney/disneycruise/home/HomeScreenContent$DisneyUnchartedAdventure;", "magicBand", "Lcom/go/disney/disneycruise/home/HomeScreenContent$MagicBand;", "<init>", "(Lcom/go/disney/disneycruise/home/HomeScreenContent$Bookables;Ljava/util/List;Lcom/go/disney/disneycruise/home/HomeScreenContent$MusterDrillContent;Lcom/go/disney/disneycruise/home/HomeScreenContent$RecentTransactionsModel;Lcom/go/disney/disneycruise/home/HomeScreenContent$DisneyUnchartedAdventure;Lcom/go/disney/disneycruise/home/HomeScreenContent$MagicBand;)V", "getBookables", "()Lcom/go/disney/disneycruise/home/HomeScreenContent$Bookables;", "getVirtualQueues", "()Ljava/util/List;", "getMusterDrill", "()Lcom/go/disney/disneycruise/home/HomeScreenContent$MusterDrillContent;", "getRecentTransactions", "()Lcom/go/disney/disneycruise/home/HomeScreenContent$RecentTransactionsModel;", "getDisneyUnchartedAdventure", "()Lcom/go/disney/disneycruise/home/HomeScreenContent$DisneyUnchartedAdventure;", "getMagicBand", "()Lcom/go/disney/disneycruise/home/HomeScreenContent$MagicBand;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", AnalyticsConstants.BOOKABLES, "VirtualQueue", "MusterDrillContent", "RecentTransactionsModel", AnalyticsConstants.DISNEY_UNCHARTED_ADVENTURE, "MagicBand", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class HomeScreenContent implements Serializable {
    public static final int $stable = 8;
    private final Bookables bookables;
    private final DisneyUnchartedAdventure disneyUnchartedAdventure;
    private final MagicBand magicBand;
    private final MusterDrillContent musterDrill;
    private final RecentTransactionsModel recentTransactions;
    private final List<VirtualQueue> virtualQueues;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HomeScreenContent copy$default(HomeScreenContent homeScreenContent, Bookables bookables, List list, MusterDrillContent musterDrillContent, RecentTransactionsModel recentTransactionsModel, DisneyUnchartedAdventure disneyUnchartedAdventure, MagicBand magicBand, int i, Object obj) {
        if ((i & 1) != 0) {
            bookables = homeScreenContent.bookables;
        }
        if ((i & 2) != 0) {
            list = homeScreenContent.virtualQueues;
        }
        if ((i & 4) != 0) {
            musterDrillContent = homeScreenContent.musterDrill;
        }
        if ((i & 8) != 0) {
            recentTransactionsModel = homeScreenContent.recentTransactions;
        }
        if ((i & 16) != 0) {
            disneyUnchartedAdventure = homeScreenContent.disneyUnchartedAdventure;
        }
        if ((i & 32) != 0) {
            magicBand = homeScreenContent.magicBand;
        }
        DisneyUnchartedAdventure disneyUnchartedAdventure2 = disneyUnchartedAdventure;
        MagicBand magicBand2 = magicBand;
        return homeScreenContent.copy(bookables, list, musterDrillContent, recentTransactionsModel, disneyUnchartedAdventure2, magicBand2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Bookables getBookables() {
        return this.bookables;
    }

    public final List<VirtualQueue> component2() {
        return this.virtualQueues;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MusterDrillContent getMusterDrill() {
        return this.musterDrill;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final RecentTransactionsModel getRecentTransactions() {
        return this.recentTransactions;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final DisneyUnchartedAdventure getDisneyUnchartedAdventure() {
        return this.disneyUnchartedAdventure;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final MagicBand getMagicBand() {
        return this.magicBand;
    }

    public final HomeScreenContent copy(Bookables bookables, List<VirtualQueue> virtualQueues, MusterDrillContent musterDrill, RecentTransactionsModel recentTransactions, DisneyUnchartedAdventure disneyUnchartedAdventure, MagicBand magicBand) {
        Intrinsics.checkNotNullParameter(bookables, "bookables");
        return new HomeScreenContent(bookables, virtualQueues, musterDrill, recentTransactions, disneyUnchartedAdventure, magicBand);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HomeScreenContent)) {
            return false;
        }
        HomeScreenContent homeScreenContent = (HomeScreenContent) other;
        return Intrinsics.areEqual(this.bookables, homeScreenContent.bookables) && Intrinsics.areEqual(this.virtualQueues, homeScreenContent.virtualQueues) && Intrinsics.areEqual(this.musterDrill, homeScreenContent.musterDrill) && Intrinsics.areEqual(this.recentTransactions, homeScreenContent.recentTransactions) && Intrinsics.areEqual(this.disneyUnchartedAdventure, homeScreenContent.disneyUnchartedAdventure) && Intrinsics.areEqual(this.magicBand, homeScreenContent.magicBand);
    }

    public int hashCode() {
        int iHashCode = this.bookables.hashCode() * 31;
        List<VirtualQueue> list = this.virtualQueues;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        MusterDrillContent musterDrillContent = this.musterDrill;
        int iHashCode3 = (iHashCode2 + (musterDrillContent == null ? 0 : musterDrillContent.hashCode())) * 31;
        RecentTransactionsModel recentTransactionsModel = this.recentTransactions;
        int iHashCode4 = (iHashCode3 + (recentTransactionsModel == null ? 0 : recentTransactionsModel.hashCode())) * 31;
        DisneyUnchartedAdventure disneyUnchartedAdventure = this.disneyUnchartedAdventure;
        int iHashCode5 = (iHashCode4 + (disneyUnchartedAdventure == null ? 0 : disneyUnchartedAdventure.hashCode())) * 31;
        MagicBand magicBand = this.magicBand;
        return iHashCode5 + (magicBand != null ? magicBand.hashCode() : 0);
    }

    public String toString() {
        return "HomeScreenContent(bookables=" + this.bookables + ", virtualQueues=" + this.virtualQueues + ", musterDrill=" + this.musterDrill + ", recentTransactions=" + this.recentTransactions + ", disneyUnchartedAdventure=" + this.disneyUnchartedAdventure + ", magicBand=" + this.magicBand + ')';
    }

    public HomeScreenContent(Bookables bookables, List<VirtualQueue> list, MusterDrillContent musterDrillContent, RecentTransactionsModel recentTransactionsModel, DisneyUnchartedAdventure disneyUnchartedAdventure, MagicBand magicBand) {
        Intrinsics.checkNotNullParameter(bookables, "bookables");
        this.bookables = bookables;
        this.virtualQueues = list;
        this.musterDrill = musterDrillContent;
        this.recentTransactions = recentTransactionsModel;
        this.disneyUnchartedAdventure = disneyUnchartedAdventure;
        this.magicBand = magicBand;
    }

    public final Bookables getBookables() {
        return this.bookables;
    }

    public final List<VirtualQueue> getVirtualQueues() {
        return this.virtualQueues;
    }

    public final MusterDrillContent getMusterDrill() {
        return this.musterDrill;
    }

    public final RecentTransactionsModel getRecentTransactions() {
        return this.recentTransactions;
    }

    public final DisneyUnchartedAdventure getDisneyUnchartedAdventure() {
        return this.disneyUnchartedAdventure;
    }

    public final MagicBand getMagicBand() {
        return this.magicBand;
    }

    /* JADX INFO: compiled from: HomeScreenContent.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0016B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/go/disney/disneycruise/home/HomeScreenContent$Bookables;", "", "code", "", OnBoardMetricsAnalyticsConstants.SECTIONS, "", "Lcom/go/disney/disneycruise/home/HomeScreenContent$Bookables$Section;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getCode", "()Ljava/lang/String;", "getSections", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Section", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class Bookables {
        public static final int $stable = 8;
        private final String code;
        private final List<Section> sections;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Bookables copy$default(Bookables bookables, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = bookables.code;
            }
            if ((i & 2) != 0) {
                list = bookables.sections;
            }
            return bookables.copy(str, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCode() {
            return this.code;
        }

        public final List<Section> component2() {
            return this.sections;
        }

        public final Bookables copy(String code, List<Section> sections) {
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(sections, OnBoardMetricsAnalyticsConstants.SECTIONS);
            return new Bookables(code, sections);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Bookables)) {
                return false;
            }
            Bookables bookables = (Bookables) other;
            return Intrinsics.areEqual(this.code, bookables.code) && Intrinsics.areEqual(this.sections, bookables.sections);
        }

        public int hashCode() {
            return (this.code.hashCode() * 31) + this.sections.hashCode();
        }

        public String toString() {
            return "Bookables(code=" + this.code + ", sections=" + this.sections + ')';
        }

        public Bookables(String str, List<Section> list) {
            Intrinsics.checkNotNullParameter(str, "code");
            Intrinsics.checkNotNullParameter(list, OnBoardMetricsAnalyticsConstants.SECTIONS);
            this.code = str;
            this.sections = list;
        }

        public final String getCode() {
            return this.code;
        }

        public final List<Section> getSections() {
            return this.sections;
        }

        /* JADX INFO: compiled from: HomeScreenContent.kt */
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001eB/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0096\u0002J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J9\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\t\u0010\u001c\u001a\u00020\u0012HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/go/disney/disneycruise/home/HomeScreenContent$Bookables$Section;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "code", "", "description", "tiles", "", "Lcom/go/disney/disneycruise/home/HomeScreenContent$Bookables$Section$Tile;", "title", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getDescription", "getTiles", "()Ljava/util/List;", "getTitle", "getViewType", "", "equals", "", "other", "", "component1", "component2", "component3", "component4", "copy", "hashCode", "toString", "Tile", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public static final /* data */ class Section implements RecyclerViewType {
            public static final int $stable = 8;
            private final String code;
            private final String description;
            private final List<Tile> tiles;
            private final String title;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Section copy$default(Section section, String str, String str2, List list, String str3, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = section.code;
                }
                if ((i & 2) != 0) {
                    str2 = section.description;
                }
                if ((i & 4) != 0) {
                    list = section.tiles;
                }
                if ((i & 8) != 0) {
                    str3 = section.title;
                }
                return section.copy(str, str2, list, str3);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getCode() {
                return this.code;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getDescription() {
                return this.description;
            }

            public final List<Tile> component3() {
                return this.tiles;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            public final Section copy(String code, String description, List<Tile> tiles, String title) {
                Intrinsics.checkNotNullParameter(code, "code");
                Intrinsics.checkNotNullParameter(tiles, "tiles");
                Intrinsics.checkNotNullParameter(title, "title");
                return new Section(code, description, tiles, title);
            }

            public int hashCode() {
                int iHashCode = this.code.hashCode() * 31;
                String str = this.description;
                return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.tiles.hashCode()) * 31) + this.title.hashCode();
            }

            public String toString() {
                return "Section(code=" + this.code + ", description=" + this.description + ", tiles=" + this.tiles + ", title=" + this.title + ')';
            }

            public Section(String str, String str2, List<Tile> list, String str3) {
                Intrinsics.checkNotNullParameter(str, "code");
                Intrinsics.checkNotNullParameter(list, "tiles");
                Intrinsics.checkNotNullParameter(str3, "title");
                this.code = str;
                this.description = str2;
                this.tiles = list;
                this.title = str3;
            }

            public final String getCode() {
                return this.code;
            }

            public final String getDescription() {
                return this.description;
            }

            public final List<Tile> getTiles() {
                return this.tiles;
            }

            public final String getTitle() {
                return this.title;
            }

            public int getViewType() {
                return ViewType.BOOKABLE_DASHBOARD_SECTION.ordinal();
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!Intrinsics.areEqual(other != null ? other.getClass() : null, Section.class)) {
                    return false;
                }
                Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.go.disney.disneycruise.home.HomeScreenContent.Bookables.Section");
                Section section = (Section) other;
                return Intrinsics.areEqual(this.code, section.code) && CollectionsUtils.equals(this.tiles, section.tiles) && Intrinsics.areEqual(this.title, section.title);
            }

            /* JADX INFO: compiled from: HomeScreenContent.kt */
            @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0087\b\u0018\u0000  2\u00020\u0001:\u0002 !B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0096\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\bHÆ\u0003J=\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\t\u0010\u001e\u001a\u00020\u0017HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\""}, d2 = {"Lcom/go/disney/disneycruise/home/HomeScreenContent$Bookables$Section$Tile;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", OnBoardMetricsAnalyticsConstants.ACTION, "", "code", "label", "icon", OnBoardMetricsAnalyticsConstants.MEDIA, "Lcom/go/disney/disneycruise/home/HomeScreenContent$Bookables$Section$Tile$Media;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/home/HomeScreenContent$Bookables$Section$Tile$Media;)V", "getAction", "()Ljava/lang/String;", "getCode", "getLabel", "getIcon", "getMedia", "()Lcom/go/disney/disneycruise/home/HomeScreenContent$Bookables$Section$Tile$Media;", "equals", "", "other", "", "getViewType", "", "component1", "component2", "component3", "component4", "component5", "copy", "hashCode", "toString", "Companion", "Media", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
            public static final /* data */ class Tile implements RecyclerViewType {
                public static final int $stable = 0;

                /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
                public static final Companion INSTANCE = new Companion(null);
                private static final String VALID_CODE = "1001";
                private final String action;
                private final String code;
                private final String icon;
                private final String label;
                private final Media media;

                public static /* synthetic */ Tile copy$default(Tile tile, String str, String str2, String str3, String str4, Media media, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = tile.action;
                    }
                    if ((i & 2) != 0) {
                        str2 = tile.code;
                    }
                    if ((i & 4) != 0) {
                        str3 = tile.label;
                    }
                    if ((i & 8) != 0) {
                        str4 = tile.icon;
                    }
                    if ((i & 16) != 0) {
                        media = tile.media;
                    }
                    Media media2 = media;
                    String str5 = str3;
                    return tile.copy(str, str2, str5, str4, media2);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getAction() {
                    return this.action;
                }

                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getCode() {
                    return this.code;
                }

                /* JADX INFO: renamed from: component3, reason: from getter */
                public final String getLabel() {
                    return this.label;
                }

                /* JADX INFO: renamed from: component4, reason: from getter */
                public final String getIcon() {
                    return this.icon;
                }

                /* JADX INFO: renamed from: component5, reason: from getter */
                public final Media getMedia() {
                    return this.media;
                }

                public final Tile copy(String action, String code, String label, String icon, Media media) {
                    Intrinsics.checkNotNullParameter(action, OnBoardMetricsAnalyticsConstants.ACTION);
                    Intrinsics.checkNotNullParameter(code, "code");
                    Intrinsics.checkNotNullParameter(label, "label");
                    Intrinsics.checkNotNullParameter(icon, "icon");
                    return new Tile(action, code, label, icon, media);
                }

                public int hashCode() {
                    int iHashCode = ((((((this.action.hashCode() * 31) + this.code.hashCode()) * 31) + this.label.hashCode()) * 31) + this.icon.hashCode()) * 31;
                    Media media = this.media;
                    return iHashCode + (media == null ? 0 : media.hashCode());
                }

                public String toString() {
                    return "Tile(action=" + this.action + ", code=" + this.code + ", label=" + this.label + ", icon=" + this.icon + ", media=" + this.media + ')';
                }

                public Tile(String str, String str2, String str3, String str4, Media media) {
                    Intrinsics.checkNotNullParameter(str, OnBoardMetricsAnalyticsConstants.ACTION);
                    Intrinsics.checkNotNullParameter(str2, "code");
                    Intrinsics.checkNotNullParameter(str3, "label");
                    Intrinsics.checkNotNullParameter(str4, "icon");
                    this.action = str;
                    this.code = str2;
                    this.label = str3;
                    this.icon = str4;
                    this.media = media;
                }

                public final String getAction() {
                    return this.action;
                }

                public final String getCode() {
                    return this.code;
                }

                public final String getLabel() {
                    return this.label;
                }

                public final String getIcon() {
                    return this.icon;
                }

                public final Media getMedia() {
                    return this.media;
                }

                /* JADX INFO: compiled from: HomeScreenContent.kt */
                @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/home/HomeScreenContent$Bookables$Section$Tile$Companion;", "", "<init>", "()V", "VALID_CODE", "", "getValidTiles", "", "Lcom/go/disney/disneycruise/home/HomeScreenContent$Bookables$Section$Tile;", "tiles", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
                @SourceDebugExtension({"SMAP\nHomeScreenContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeScreenContent.kt\ncom/go/disney/disneycruise/home/HomeScreenContent$Bookables$Section$Tile$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,126:1\n774#2:127\n865#2,2:128\n*S KotlinDebug\n*F\n+ 1 HomeScreenContent.kt\ncom/go/disney/disneycruise/home/HomeScreenContent$Bookables$Section$Tile$Companion\n*L\n58#1:127\n58#1:128,2\n*E\n"})
                public static final class Companion {
                    public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                        this();
                    }

                    private Companion() {
                    }

                    public final List<Tile> getValidTiles(List<Tile> tiles) {
                        Intrinsics.checkNotNullParameter(tiles, "tiles");
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : tiles) {
                            if (Intrinsics.areEqual(((Tile) obj).getCode(), Tile.VALID_CODE)) {
                                arrayList.add(obj);
                            }
                        }
                        return arrayList;
                    }
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!Intrinsics.areEqual(other != null ? other.getClass() : null, Tile.class)) {
                        return false;
                    }
                    Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.go.disney.disneycruise.home.HomeScreenContent.Bookables.Section.Tile");
                    Tile tile = (Tile) other;
                    return Intrinsics.areEqual(this.action, tile.action) && Intrinsics.areEqual(this.code, tile.code) && Intrinsics.areEqual(this.label, tile.label) && Intrinsics.areEqual(this.icon, tile.icon) && Intrinsics.areEqual(this.media, tile.media);
                }

                public int getViewType() {
                    return ViewType.BOOKABLE_TILE_ITEM.ordinal();
                }

                /* JADX INFO: compiled from: HomeScreenContent.kt */
                @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/go/disney/disneycruise/home/HomeScreenContent$Bookables$Section$Tile$Media;", "", "code", "", OnBoardMetricsAnalyticsConstants.MEDIA_PATH, OnBoardMetricsAnalyticsConstants.MEDIA_TYPE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getMediaPath", "getMediaType", "equals", "", "other", "component1", "component2", "component3", "copy", "hashCode", "", "toString", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
                public static final /* data */ class Media {
                    public static final int $stable = 0;
                    private final String code;
                    private final String mediaPath;
                    private final String mediaType;

                    public static /* synthetic */ Media copy$default(Media media, String str, String str2, String str3, int i, Object obj) {
                        if ((i & 1) != 0) {
                            str = media.code;
                        }
                        if ((i & 2) != 0) {
                            str2 = media.mediaPath;
                        }
                        if ((i & 4) != 0) {
                            str3 = media.mediaType;
                        }
                        return media.copy(str, str2, str3);
                    }

                    /* JADX INFO: renamed from: component1, reason: from getter */
                    public final String getCode() {
                        return this.code;
                    }

                    /* JADX INFO: renamed from: component2, reason: from getter */
                    public final String getMediaPath() {
                        return this.mediaPath;
                    }

                    /* JADX INFO: renamed from: component3, reason: from getter */
                    public final String getMediaType() {
                        return this.mediaType;
                    }

                    public final Media copy(String code, String mediaPath, String mediaType) {
                        Intrinsics.checkNotNullParameter(code, "code");
                        Intrinsics.checkNotNullParameter(mediaPath, OnBoardMetricsAnalyticsConstants.MEDIA_PATH);
                        Intrinsics.checkNotNullParameter(mediaType, OnBoardMetricsAnalyticsConstants.MEDIA_TYPE);
                        return new Media(code, mediaPath, mediaType);
                    }

                    public int hashCode() {
                        return (((this.code.hashCode() * 31) + this.mediaPath.hashCode()) * 31) + this.mediaType.hashCode();
                    }

                    public String toString() {
                        return "Media(code=" + this.code + ", mediaPath=" + this.mediaPath + ", mediaType=" + this.mediaType + ')';
                    }

                    public Media(String str, String str2, String str3) {
                        Intrinsics.checkNotNullParameter(str, "code");
                        Intrinsics.checkNotNullParameter(str2, OnBoardMetricsAnalyticsConstants.MEDIA_PATH);
                        Intrinsics.checkNotNullParameter(str3, OnBoardMetricsAnalyticsConstants.MEDIA_TYPE);
                        this.code = str;
                        this.mediaPath = str2;
                        this.mediaType = str3;
                    }

                    public final String getCode() {
                        return this.code;
                    }

                    public final String getMediaPath() {
                        return this.mediaPath;
                    }

                    public final String getMediaType() {
                        return this.mediaType;
                    }

                    public boolean equals(Object other) {
                        if (this == other) {
                            return true;
                        }
                        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, Media.class)) {
                            return false;
                        }
                        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.go.disney.disneycruise.home.HomeScreenContent.Bookables.Section.Tile.Media");
                        Media media = (Media) other;
                        return Intrinsics.areEqual(this.code, media.code) && Intrinsics.areEqual(this.mediaPath, media.mediaPath) && Intrinsics.areEqual(this.mediaType, media.mediaType);
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: HomeScreenContent.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/go/disney/disneycruise/home/HomeScreenContent$VirtualQueue;", "", "queueName", "", "<init>", "(Ljava/lang/String;)V", "getQueueName", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class VirtualQueue {
        public static final int $stable = 0;
        private final String queueName;

        public static /* synthetic */ VirtualQueue copy$default(VirtualQueue virtualQueue, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = virtualQueue.queueName;
            }
            return virtualQueue.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getQueueName() {
            return this.queueName;
        }

        public final VirtualQueue copy(String queueName) {
            Intrinsics.checkNotNullParameter(queueName, "queueName");
            return new VirtualQueue(queueName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof VirtualQueue) && Intrinsics.areEqual(this.queueName, ((VirtualQueue) other).queueName);
        }

        public int hashCode() {
            return this.queueName.hashCode();
        }

        public String toString() {
            return "VirtualQueue(queueName=" + this.queueName + ')';
        }

        public VirtualQueue(String str) {
            Intrinsics.checkNotNullParameter(str, "queueName");
            this.queueName = str;
        }

        public final String getQueueName() {
            return this.queueName;
        }
    }

    /* JADX INFO: compiled from: HomeScreenContent.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\f\u001a\u00020\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/go/disney/disneycruise/home/HomeScreenContent$MusterDrillContent;", "", "code", "", OnBoardMetricsAnalyticsConstants.SECTIONS, "Lcom/google/gson/JsonElement;", "<init>", "(Ljava/lang/String;Lcom/google/gson/JsonElement;)V", "getCode", "()Ljava/lang/String;", "getSections", "()Lcom/google/gson/JsonElement;", "getSectionsJsonString", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class MusterDrillContent {
        public static final int $stable = 8;
        private final String code;
        private final JsonElement sections;

        public static /* synthetic */ MusterDrillContent copy$default(MusterDrillContent musterDrillContent, String str, JsonElement jsonElement, int i, Object obj) {
            if ((i & 1) != 0) {
                str = musterDrillContent.code;
            }
            if ((i & 2) != 0) {
                jsonElement = musterDrillContent.sections;
            }
            return musterDrillContent.copy(str, jsonElement);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCode() {
            return this.code;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final JsonElement getSections() {
            return this.sections;
        }

        public final MusterDrillContent copy(String code, JsonElement sections) {
            Intrinsics.checkNotNullParameter(code, "code");
            return new MusterDrillContent(code, sections);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MusterDrillContent)) {
                return false;
            }
            MusterDrillContent musterDrillContent = (MusterDrillContent) other;
            return Intrinsics.areEqual(this.code, musterDrillContent.code) && Intrinsics.areEqual(this.sections, musterDrillContent.sections);
        }

        public int hashCode() {
            int iHashCode = this.code.hashCode() * 31;
            JsonElement jsonElement = this.sections;
            return iHashCode + (jsonElement == null ? 0 : jsonElement.hashCode());
        }

        public String toString() {
            return "MusterDrillContent(code=" + this.code + ", sections=" + this.sections + ')';
        }

        public MusterDrillContent(String str, JsonElement jsonElement) {
            Intrinsics.checkNotNullParameter(str, "code");
            this.code = str;
            this.sections = jsonElement;
        }

        public final String getCode() {
            return this.code;
        }

        public final JsonElement getSections() {
            return this.sections;
        }

        public final String getSectionsJsonString() {
            String string;
            JsonElement jsonElement = this.sections;
            return (jsonElement == null || (string = jsonElement.toString()) == null) ? "" : string;
        }
    }

    /* JADX INFO: compiled from: HomeScreenContent.kt */
    @Keep
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/go/disney/disneycruise/home/HomeScreenContent$RecentTransactionsModel;", "", "content", "Lcom/google/gson/JsonElement;", "contentAccessibility", "orders", "ctaButton", "<init>", "(Lcom/google/gson/JsonElement;Lcom/google/gson/JsonElement;Lcom/google/gson/JsonElement;Lcom/google/gson/JsonElement;)V", "getContent", "()Lcom/google/gson/JsonElement;", "getContentAccessibility", "getOrders", "getCtaButton", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class RecentTransactionsModel {
        public static final int $stable = 8;
        private final JsonElement content;
        private final JsonElement contentAccessibility;
        private final JsonElement ctaButton;
        private final JsonElement orders;

        public RecentTransactionsModel() {
            this(null, null, null, null, 15, null);
        }

        public static /* synthetic */ RecentTransactionsModel copy$default(RecentTransactionsModel recentTransactionsModel, JsonElement jsonElement, JsonElement jsonElement2, JsonElement jsonElement3, JsonElement jsonElement4, int i, Object obj) {
            if ((i & 1) != 0) {
                jsonElement = recentTransactionsModel.content;
            }
            if ((i & 2) != 0) {
                jsonElement2 = recentTransactionsModel.contentAccessibility;
            }
            if ((i & 4) != 0) {
                jsonElement3 = recentTransactionsModel.orders;
            }
            if ((i & 8) != 0) {
                jsonElement4 = recentTransactionsModel.ctaButton;
            }
            return recentTransactionsModel.copy(jsonElement, jsonElement2, jsonElement3, jsonElement4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final JsonElement getContent() {
            return this.content;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final JsonElement getContentAccessibility() {
            return this.contentAccessibility;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final JsonElement getOrders() {
            return this.orders;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final JsonElement getCtaButton() {
            return this.ctaButton;
        }

        public final RecentTransactionsModel copy(JsonElement content, JsonElement contentAccessibility, JsonElement orders, JsonElement ctaButton) {
            return new RecentTransactionsModel(content, contentAccessibility, orders, ctaButton);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RecentTransactionsModel)) {
                return false;
            }
            RecentTransactionsModel recentTransactionsModel = (RecentTransactionsModel) other;
            return Intrinsics.areEqual(this.content, recentTransactionsModel.content) && Intrinsics.areEqual(this.contentAccessibility, recentTransactionsModel.contentAccessibility) && Intrinsics.areEqual(this.orders, recentTransactionsModel.orders) && Intrinsics.areEqual(this.ctaButton, recentTransactionsModel.ctaButton);
        }

        public int hashCode() {
            JsonElement jsonElement = this.content;
            int iHashCode = (jsonElement == null ? 0 : jsonElement.hashCode()) * 31;
            JsonElement jsonElement2 = this.contentAccessibility;
            int iHashCode2 = (iHashCode + (jsonElement2 == null ? 0 : jsonElement2.hashCode())) * 31;
            JsonElement jsonElement3 = this.orders;
            int iHashCode3 = (iHashCode2 + (jsonElement3 == null ? 0 : jsonElement3.hashCode())) * 31;
            JsonElement jsonElement4 = this.ctaButton;
            return iHashCode3 + (jsonElement4 != null ? jsonElement4.hashCode() : 0);
        }

        public String toString() {
            return "RecentTransactionsModel(content=" + this.content + ", contentAccessibility=" + this.contentAccessibility + ", orders=" + this.orders + ", ctaButton=" + this.ctaButton + ')';
        }

        public RecentTransactionsModel(JsonElement jsonElement, JsonElement jsonElement2, JsonElement jsonElement3, JsonElement jsonElement4) {
            this.content = jsonElement;
            this.contentAccessibility = jsonElement2;
            this.orders = jsonElement3;
            this.ctaButton = jsonElement4;
        }

        public /* synthetic */ RecentTransactionsModel(JsonElement jsonElement, JsonElement jsonElement2, JsonElement jsonElement3, JsonElement jsonElement4, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : jsonElement, (i & 2) != 0 ? null : jsonElement2, (i & 4) != 0 ? null : jsonElement3, (i & 8) != 0 ? null : jsonElement4);
        }

        public final JsonElement getContent() {
            return this.content;
        }

        public final JsonElement getContentAccessibility() {
            return this.contentAccessibility;
        }

        public final JsonElement getOrders() {
            return this.orders;
        }

        public final JsonElement getCtaButton() {
            return this.ctaButton;
        }
    }

    /* JADX INFO: compiled from: HomeScreenContent.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/go/disney/disneycruise/home/HomeScreenContent$DisneyUnchartedAdventure;", "", "code", "", OnBoardMetricsAnalyticsConstants.SECTIONS, "Lcom/google/gson/JsonElement;", "<init>", "(Ljava/lang/String;Lcom/google/gson/JsonElement;)V", "getCode", "()Ljava/lang/String;", "getSections", "()Lcom/google/gson/JsonElement;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class DisneyUnchartedAdventure {
        public static final int $stable = 8;
        private final String code;
        private final JsonElement sections;

        public static /* synthetic */ DisneyUnchartedAdventure copy$default(DisneyUnchartedAdventure disneyUnchartedAdventure, String str, JsonElement jsonElement, int i, Object obj) {
            if ((i & 1) != 0) {
                str = disneyUnchartedAdventure.code;
            }
            if ((i & 2) != 0) {
                jsonElement = disneyUnchartedAdventure.sections;
            }
            return disneyUnchartedAdventure.copy(str, jsonElement);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCode() {
            return this.code;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final JsonElement getSections() {
            return this.sections;
        }

        public final DisneyUnchartedAdventure copy(String code, JsonElement sections) {
            Intrinsics.checkNotNullParameter(code, "code");
            return new DisneyUnchartedAdventure(code, sections);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DisneyUnchartedAdventure)) {
                return false;
            }
            DisneyUnchartedAdventure disneyUnchartedAdventure = (DisneyUnchartedAdventure) other;
            return Intrinsics.areEqual(this.code, disneyUnchartedAdventure.code) && Intrinsics.areEqual(this.sections, disneyUnchartedAdventure.sections);
        }

        public int hashCode() {
            int iHashCode = this.code.hashCode() * 31;
            JsonElement jsonElement = this.sections;
            return iHashCode + (jsonElement == null ? 0 : jsonElement.hashCode());
        }

        public String toString() {
            return "DisneyUnchartedAdventure(code=" + this.code + ", sections=" + this.sections + ')';
        }

        public DisneyUnchartedAdventure(String str, JsonElement jsonElement) {
            Intrinsics.checkNotNullParameter(str, "code");
            this.code = str;
            this.sections = jsonElement;
        }

        public final String getCode() {
            return this.code;
        }

        public final JsonElement getSections() {
            return this.sections;
        }
    }

    /* JADX INFO: compiled from: HomeScreenContent.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/go/disney/disneycruise/home/HomeScreenContent$MagicBand;", "", "code", "", OnBoardMetricsAnalyticsConstants.SECTIONS, "Lcom/google/gson/JsonElement;", "<init>", "(Ljava/lang/String;Lcom/google/gson/JsonElement;)V", "getCode", "()Ljava/lang/String;", "getSections", "()Lcom/google/gson/JsonElement;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class MagicBand {
        public static final int $stable = 8;
        private final String code;
        private final JsonElement sections;

        public static /* synthetic */ MagicBand copy$default(MagicBand magicBand, String str, JsonElement jsonElement, int i, Object obj) {
            if ((i & 1) != 0) {
                str = magicBand.code;
            }
            if ((i & 2) != 0) {
                jsonElement = magicBand.sections;
            }
            return magicBand.copy(str, jsonElement);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCode() {
            return this.code;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final JsonElement getSections() {
            return this.sections;
        }

        public final MagicBand copy(String code, JsonElement sections) {
            Intrinsics.checkNotNullParameter(code, "code");
            return new MagicBand(code, sections);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MagicBand)) {
                return false;
            }
            MagicBand magicBand = (MagicBand) other;
            return Intrinsics.areEqual(this.code, magicBand.code) && Intrinsics.areEqual(this.sections, magicBand.sections);
        }

        public int hashCode() {
            int iHashCode = this.code.hashCode() * 31;
            JsonElement jsonElement = this.sections;
            return iHashCode + (jsonElement == null ? 0 : jsonElement.hashCode());
        }

        public String toString() {
            return "MagicBand(code=" + this.code + ", sections=" + this.sections + ')';
        }

        public MagicBand(String str, JsonElement jsonElement) {
            Intrinsics.checkNotNullParameter(str, "code");
            this.code = str;
            this.sections = jsonElement;
        }

        public final String getCode() {
            return this.code;
        }

        public final JsonElement getSections() {
            return this.sections;
        }
    }
}
