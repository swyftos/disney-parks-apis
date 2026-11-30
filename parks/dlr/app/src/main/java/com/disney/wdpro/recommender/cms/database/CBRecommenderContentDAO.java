package com.disney.wdpro.recommender.cms.database;

import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.dash.g;
import com.disney.wdpro.recommender.cms.database.dto.VirtualQueueDocument;
import com.disney.wdpro.recommender.cms.database.dto.model.CreatePartyData;
import com.disney.wdpro.recommender.cms.database.dto.model.DashboardData;
import com.disney.wdpro.recommender.cms.database.dto.model.DateAndParkData;
import com.disney.wdpro.recommender.cms.database.dto.model.ExperiencesData;
import com.disney.wdpro.recommender.cms.database.dto.model.GeniePlusData;
import com.disney.wdpro.recommender.cms.database.dto.model.GetExpeditedAccessData;
import com.disney.wdpro.recommender.cms.database.dto.model.GetFlexExpeditedAccessData;
import com.disney.wdpro.recommender.cms.database.dto.model.GlobalsData;
import com.disney.wdpro.recommender.cms.database.dto.model.InterestsData;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryData;
import com.disney.wdpro.recommender.cms.database.dto.model.JoinVirtualQueueData;
import com.disney.wdpro.recommender.cms.database.dto.model.JustAMomentData;
import com.disney.wdpro.recommender.cms.database.dto.model.NotSoFastData;
import com.disney.wdpro.recommender.cms.database.dto.model.ParkTimeData;
import com.disney.wdpro.recommender.cms.database.dto.model.PreferencesData;
import com.disney.wdpro.recommender.cms.database.dto.model.RemovePlanData;
import com.disney.wdpro.recommender.cms.database.dto.model.SwapExperienceData;
import com.disney.wdpro.recommender.cms.database.dto.model.WelcomeData;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b!\u0010\"J\u0019\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b$\u0010%J\u0019\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b'\u0010(J\u0019\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b*\u0010+J\u0019\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b-\u0010.J\u0019\u00100\u001a\u0004\u0018\u00010/2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b0\u00101J\u0019\u00103\u001a\u0004\u0018\u0001022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b3\u00104J\u0019\u00106\u001a\u0004\u0018\u0001052\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b6\u00107J\u0019\u00109\u001a\u0004\u0018\u0001082\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b9\u0010:J\u0019\u0010<\u001a\u0004\u0018\u00010;2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b<\u0010=J\u0019\u0010?\u001a\u0004\u0018\u00010>2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b?\u0010@J\u001d\u0010B\u001a\b\u0012\u0004\u0012\u00020\u000b0A2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\bB\u0010CJ\u001d\u0010D\u001a\b\u0012\u0004\u0012\u00020#0A2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\bD\u0010CR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010E¨\u0006F"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/CBRecommenderContentDAO;", "Lcom/disney/wdpro/recommender/cms/database/RecommenderRepository;", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "<init>", "(Lcom/disney/wdpro/dash/couchbase/w;)V", "", RecommenderConstants.ID, "Lcom/disney/wdpro/recommender/cms/database/dto/model/CreatePartyData;", "getCreatePartyData", "(Ljava/lang/String;)Lcom/disney/wdpro/recommender/cms/database/dto/model/CreatePartyData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/DashboardData;", "getDashboardData", "(Ljava/lang/String;)Lcom/disney/wdpro/recommender/cms/database/dto/model/DashboardData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/DateAndParkData;", "getDateAndParkData", "(Ljava/lang/String;)Lcom/disney/wdpro/recommender/cms/database/dto/model/DateAndParkData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ExperiencesData;", "getExperiencesData", "(Ljava/lang/String;)Lcom/disney/wdpro/recommender/cms/database/dto/model/ExperiencesData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/GetExpeditedAccessData;", "getGetExpeditedAccessData", "(Ljava/lang/String;)Lcom/disney/wdpro/recommender/cms/database/dto/model/GetExpeditedAccessData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/GetFlexExpeditedAccessData;", "getGetFlexExpeditedAccessData", "(Ljava/lang/String;)Lcom/disney/wdpro/recommender/cms/database/dto/model/GetFlexExpeditedAccessData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/GeniePlusData;", "getGeniePlusData", "(Ljava/lang/String;)Lcom/disney/wdpro/recommender/cms/database/dto/model/GeniePlusData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/GlobalsData;", "getGlobalsData", "(Ljava/lang/String;)Lcom/disney/wdpro/recommender/cms/database/dto/model/GlobalsData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/InterestsData;", "getInterestsData", "(Ljava/lang/String;)Lcom/disney/wdpro/recommender/cms/database/dto/model/InterestsData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ItineraryData;", "getItineraryData", "(Ljava/lang/String;)Lcom/disney/wdpro/recommender/cms/database/dto/model/ItineraryData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/JoinVirtualQueueData;", "getJoinVirtualQueueData", "(Ljava/lang/String;)Lcom/disney/wdpro/recommender/cms/database/dto/model/JoinVirtualQueueData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/JustAMomentData;", "getJustAMomentData", "(Ljava/lang/String;)Lcom/disney/wdpro/recommender/cms/database/dto/model/JustAMomentData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/NotSoFastData;", "getNotSoFastData", "(Ljava/lang/String;)Lcom/disney/wdpro/recommender/cms/database/dto/model/NotSoFastData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ParkTimeData;", "getParkTimeData", "(Ljava/lang/String;)Lcom/disney/wdpro/recommender/cms/database/dto/model/ParkTimeData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/PreferencesData;", "getPreferencesData", "(Ljava/lang/String;)Lcom/disney/wdpro/recommender/cms/database/dto/model/PreferencesData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/RemovePlanData;", "getRemovePlanData", "(Ljava/lang/String;)Lcom/disney/wdpro/recommender/cms/database/dto/model/RemovePlanData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/SwapExperienceData;", "getSwapExperienceData", "(Ljava/lang/String;)Lcom/disney/wdpro/recommender/cms/database/dto/model/SwapExperienceData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/WelcomeData;", "getWelcomeData", "(Ljava/lang/String;)Lcom/disney/wdpro/recommender/cms/database/dto/model/WelcomeData;", "Lcom/disney/wdpro/recommender/cms/database/dto/VirtualQueueDocument;", "getVirtualQueueInfo", "(Ljava/lang/String;)Lcom/disney/wdpro/recommender/cms/database/dto/VirtualQueueDocument;", "Lcom/disney/wdpro/dash/g;", "getDashboardDocumentResult", "(Ljava/lang/String;)Lcom/disney/wdpro/dash/g;", "getItineraryDocumentResult", "Lcom/disney/wdpro/dash/couchbase/w;", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CBRecommenderContentDAO implements RecommenderRepository {

    @NotNull
    private final w database;

    public CBRecommenderContentDAO(@NotNull w wVar) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        this.database = wVar;
    }

    @Override // com.disney.wdpro.recommender.cms.database.RecommenderRepository
    @Nullable
    public CreatePartyData getCreatePartyData(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, RecommenderConstants.ID);
        g document = this.database.getDocument(id, CreatePartyData.class, new CreatePartyDocumentDeserializer());
        Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
        if (document.size() > 0) {
            return (CreatePartyData) document.get(0);
        }
        return null;
    }

    @Override // com.disney.wdpro.recommender.cms.database.RecommenderRepository
    @Nullable
    public DashboardData getDashboardData(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, RecommenderConstants.ID);
        g document = this.database.getDocument(id, DashboardData.class, new DashboardDocumentDeserializer());
        Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
        if (document.size() > 0) {
            return (DashboardData) document.get(0);
        }
        return null;
    }

    @Override // com.disney.wdpro.recommender.cms.database.RecommenderRepository
    @NotNull
    public g<DashboardData> getDashboardDocumentResult(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, RecommenderConstants.ID);
        g<DashboardData> document = this.database.getDocument(id, DashboardData.class, new DashboardDocumentDeserializer());
        Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
        return document;
    }

    @Override // com.disney.wdpro.recommender.cms.database.RecommenderRepository
    @Nullable
    public DateAndParkData getDateAndParkData(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, RecommenderConstants.ID);
        g document = this.database.getDocument(id, DateAndParkData.class, new DateAndParkDocumentDeserializer());
        Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
        if (document.size() > 0) {
            return (DateAndParkData) document.get(0);
        }
        return null;
    }

    @Override // com.disney.wdpro.recommender.cms.database.RecommenderRepository
    @Nullable
    public ExperiencesData getExperiencesData(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, RecommenderConstants.ID);
        g document = this.database.getDocument(id, ExperiencesData.class, new ExperiencesDocumentDeserializer());
        Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
        if (document.size() > 0) {
            return (ExperiencesData) document.get(0);
        }
        return null;
    }

    @Override // com.disney.wdpro.recommender.cms.database.RecommenderRepository
    @Nullable
    public GeniePlusData getGeniePlusData(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, RecommenderConstants.ID);
        g document = this.database.getDocument(id, GeniePlusData.class, new GeniePlusDocumentDeserializer());
        Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
        if (document.size() > 0) {
            return (GeniePlusData) document.get(0);
        }
        return null;
    }

    @Override // com.disney.wdpro.recommender.cms.database.RecommenderRepository
    @Nullable
    public GetExpeditedAccessData getGetExpeditedAccessData(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, RecommenderConstants.ID);
        g document = this.database.getDocument(id, GetExpeditedAccessData.class, new GetExpeditedAccessDocumentDeserializer());
        Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
        if (document.size() > 0) {
            return (GetExpeditedAccessData) document.get(0);
        }
        return null;
    }

    @Override // com.disney.wdpro.recommender.cms.database.RecommenderRepository
    @Nullable
    public GetFlexExpeditedAccessData getGetFlexExpeditedAccessData(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, RecommenderConstants.ID);
        g document = this.database.getDocument(id, GetFlexExpeditedAccessData.class, new GetFlexExpeditedAccessDocumentDeserializer());
        Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
        if (document.size() > 0) {
            return (GetFlexExpeditedAccessData) document.get(0);
        }
        return null;
    }

    @Override // com.disney.wdpro.recommender.cms.database.RecommenderRepository
    @Nullable
    public GlobalsData getGlobalsData(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, RecommenderConstants.ID);
        g document = this.database.getDocument(id, GlobalsData.class, new GlobalsDocumentDeserializer());
        Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
        if (document.size() > 0) {
            return (GlobalsData) document.get(0);
        }
        return null;
    }

    @Override // com.disney.wdpro.recommender.cms.database.RecommenderRepository
    @Nullable
    public InterestsData getInterestsData(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, RecommenderConstants.ID);
        g document = this.database.getDocument(id, InterestsData.class, new InterestsDocumentDeserializer());
        Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
        if (document.size() > 0) {
            return (InterestsData) document.get(0);
        }
        return null;
    }

    @Override // com.disney.wdpro.recommender.cms.database.RecommenderRepository
    @Nullable
    public ItineraryData getItineraryData(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, RecommenderConstants.ID);
        g document = this.database.getDocument(id, ItineraryData.class, new ItineraryDocumentDeserializer());
        Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
        if (document.size() > 0) {
            return (ItineraryData) document.get(0);
        }
        return null;
    }

    @Override // com.disney.wdpro.recommender.cms.database.RecommenderRepository
    @NotNull
    public g<ItineraryData> getItineraryDocumentResult(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, RecommenderConstants.ID);
        g<ItineraryData> document = this.database.getDocument(id, ItineraryData.class, new ItineraryDocumentDeserializer());
        Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
        return document;
    }

    @Override // com.disney.wdpro.recommender.cms.database.RecommenderRepository
    @Nullable
    public JoinVirtualQueueData getJoinVirtualQueueData(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, RecommenderConstants.ID);
        g document = this.database.getDocument(id, JoinVirtualQueueData.class, new JoinVirtualQueueDocumentDeserializer());
        Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
        if (document.size() > 0) {
            return (JoinVirtualQueueData) document.get(0);
        }
        return null;
    }

    @Override // com.disney.wdpro.recommender.cms.database.RecommenderRepository
    @Nullable
    public JustAMomentData getJustAMomentData(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, RecommenderConstants.ID);
        g document = this.database.getDocument(id, JustAMomentData.class, new JustAMomentDocumentDeserializer());
        Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
        if (document.size() > 0) {
            return (JustAMomentData) document.get(0);
        }
        return null;
    }

    @Override // com.disney.wdpro.recommender.cms.database.RecommenderRepository
    @Nullable
    public NotSoFastData getNotSoFastData(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, RecommenderConstants.ID);
        g document = this.database.getDocument(id, NotSoFastData.class, new NotSoFastDocumentDeserializer());
        Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
        if (document.size() > 0) {
            return (NotSoFastData) document.get(0);
        }
        return null;
    }

    @Override // com.disney.wdpro.recommender.cms.database.RecommenderRepository
    @Nullable
    public ParkTimeData getParkTimeData(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, RecommenderConstants.ID);
        g document = this.database.getDocument(id, ParkTimeData.class, new ParkTimeDocumentDeserializer());
        Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
        if (!document.z0()) {
            document.z0();
            document.size();
        }
        if (document.size() > 0) {
            return (ParkTimeData) document.get(0);
        }
        return null;
    }

    @Override // com.disney.wdpro.recommender.cms.database.RecommenderRepository
    @Nullable
    public PreferencesData getPreferencesData(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, RecommenderConstants.ID);
        g document = this.database.getDocument(id, PreferencesData.class, new PreferencesDocumentDeserializer());
        Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
        if (document.size() > 0) {
            return (PreferencesData) document.get(0);
        }
        return null;
    }

    @Override // com.disney.wdpro.recommender.cms.database.RecommenderRepository
    @Nullable
    public RemovePlanData getRemovePlanData(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, RecommenderConstants.ID);
        g document = this.database.getDocument(id, RemovePlanData.class, new RemovePlanDocumentDeserializer());
        Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
        if (document.size() > 0) {
            return (RemovePlanData) document.get(0);
        }
        return null;
    }

    @Override // com.disney.wdpro.recommender.cms.database.RecommenderRepository
    @Nullable
    public SwapExperienceData getSwapExperienceData(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, RecommenderConstants.ID);
        g document = this.database.getDocument(id, SwapExperienceData.class, new SwapExperienceDocumentDeserializer());
        Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
        if (document.size() > 0) {
            return (SwapExperienceData) document.get(0);
        }
        return null;
    }

    @Override // com.disney.wdpro.recommender.cms.database.RecommenderRepository
    @Nullable
    public VirtualQueueDocument getVirtualQueueInfo(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, RecommenderConstants.ID);
        g document = this.database.getDocument(id, VirtualQueueDocument.class, new VirtualQueueDocumentDeserializer());
        Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
        if (document.size() > 0) {
            return (VirtualQueueDocument) document.get(0);
        }
        return null;
    }

    @Override // com.disney.wdpro.recommender.cms.database.RecommenderRepository
    @Nullable
    public WelcomeData getWelcomeData(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, RecommenderConstants.ID);
        g document = this.database.getDocument(id, WelcomeData.class, new WelcomeDocumentDeserializer());
        Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
        if (document.size() > 0) {
            return (WelcomeData) document.get(0);
        }
        return null;
    }
}
