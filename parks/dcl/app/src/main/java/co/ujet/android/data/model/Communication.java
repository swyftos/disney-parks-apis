package co.ujet.android.data.model;

import co.ujet.android.clean.entity.enduser.EndUser;
import co.ujet.android.commons.domain.agent.Agent;
import co.ujet.android.commons.domain.agent.VirtualAgent;
import co.ujet.android.commons.libs.uson.SerializedName;
import com.braze.Constants;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR4\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006@BX\u0087\u000e¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R(\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\r\u001a\u0004\u0018\u00010\u00128\u0006@BX\u0087\u000e¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R(\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\r\u001a\u0004\u0018\u00010\u00178\u0006@BX\u0087\u000e¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\t\u0010\u001aR(\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\r\u001a\u0004\u0018\u00010\u001b8\u0006@BX\u0087\u000e¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR \u0010!\u001a\b\u0012\u0004\u0012\u00020\u001b0 8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0018\u0010&\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b&\u0010'R(\u0010)\u001a\u0004\u0018\u00010(2\b\u0010\r\u001a\u0004\u0018\u00010(8F@BX\u0087\u000e¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001c\u0010.\u001a\u0004\u0018\u00010-8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R4\u00102\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010 2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010 8\u0006@BX\u0087\u000e¢\u0006\f\n\u0004\b2\u0010\"\u001a\u0004\b3\u0010$R(\u00105\u001a\u0004\u0018\u0001042\b\u0010\r\u001a\u0004\u0018\u0001048\u0006@BX\u0087\u000e¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108¨\u00069"}, d2 = {"Lco/ujet/android/data/model/Communication;", "", "<init>", "()V", "", "id", "I", "e", "()I", "a", "(I)V", "", "Lco/ujet/android/data/model/CommunicationMenu;", "<set-?>", OnBoardMetricsAnalyticsConstants.MENUS, "[Lco/ujet/android/data/model/CommunicationMenu;", "getMenus", "()[Lco/ujet/android/data/model/CommunicationMenu;", "Lco/ujet/android/clean/entity/enduser/EndUser;", "endUser", "Lco/ujet/android/clean/entity/enduser/EndUser;", Constants.BRAZE_PUSH_NOTIFICATION_SOUND_DEFAULT_VALUE, "()Lco/ujet/android/clean/entity/enduser/EndUser;", "Lco/ujet/android/commons/domain/agent/Agent;", "agent", "Lco/ujet/android/commons/domain/agent/Agent;", "()Lco/ujet/android/commons/domain/agent/Agent;", "Lco/ujet/android/commons/domain/agent/VirtualAgent;", "virtualAgent", "Lco/ujet/android/commons/domain/agent/VirtualAgent;", "m", "()Lco/ujet/android/commons/domain/agent/VirtualAgent;", "", "virtualAgents", "Ljava/util/List;", "getVirtualAgents", "()Ljava/util/List;", "Lco/ujet/android/data/model/Device;", "device", "Lco/ujet/android/data/model/Device;", "Lco/ujet/android/data/model/CsatSetting;", "csatSetting", "Lco/ujet/android/data/model/CsatSetting;", "c", "()Lco/ujet/android/data/model/CsatSetting;", "", "language", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "rawFeatures", "getRawFeatures", "", "surveyEnabled", "Ljava/lang/Boolean;", "k", "()Ljava/lang/Boolean;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nCommunication.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Communication.kt\nco/ujet/android/data/model/Communication\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,91:1\n1611#2,9:92\n1863#2:101\n1864#2:103\n1620#2:104\n295#2,2:105\n1#3:102\n*S KotlinDebug\n*F\n+ 1 Communication.kt\nco/ujet/android/data/model/Communication\n*L\n74#1:92,9\n74#1:101\n74#1:103\n74#1:104\n85#1:105,2\n74#1:102\n*E\n"})
public abstract class Communication {

    @SerializedName("agent")
    private Agent agent;

    @SerializedName("csat_settings")
    private CsatSetting csatSetting;

    @SerializedName("device")
    private Device device;

    @SerializedName("end_user")
    private EndUser endUser;

    @SerializedName("id")
    private int id;

    @SerializedName("lang")
    private final String language;

    @SerializedName(OnBoardMetricsAnalyticsConstants.MENUS)
    private CommunicationMenu[] menus;

    @SerializedName("features")
    private List<String> rawFeatures;

    @SerializedName("survey_enabled")
    private Boolean surveyEnabled;

    @SerializedName("virtual_agent")
    private VirtualAgent virtualAgent;

    @SerializedName("all_virtual_agents")
    private final List<VirtualAgent> virtualAgents = CollectionsKt.emptyList();

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Agent getAgent() {
        return this.agent;
    }

    public abstract String b();

    public final CsatSetting c() {
        if (this.csatSetting == null) {
            this.csatSetting = new CsatSetting(true);
        }
        return this.csatSetting;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final EndUser getEndUser() {
        return this.endUser;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }

    public final int g() {
        CommunicationMenu communicationMenu;
        CommunicationMenu[] communicationMenuArr = this.menus;
        Integer numA = (communicationMenuArr == null || (communicationMenu = (CommunicationMenu) ArraysKt.lastOrNull(communicationMenuArr)) == null) ? null : communicationMenu.a();
        if (numA == null) {
            return 0;
        }
        return numA.intValue();
    }

    public final String h() {
        CommunicationMenu communicationMenu;
        CommunicationMenu[] communicationMenuArr = this.menus;
        String strB = (communicationMenuArr == null || (communicationMenu = (CommunicationMenu) ArraysKt.lastOrNull(communicationMenuArr)) == null) ? null : communicationMenu.b();
        return strB == null ? "" : strB;
    }

    public final String i() {
        CommunicationMenu[] communicationMenuArr = this.menus;
        return (communicationMenuArr == null || communicationMenuArr.length == 0) ? "" : ArraysKt.joinToString$default(communicationMenuArr, " / ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1<CommunicationMenu, CharSequence>() { // from class: co.ujet.android.data.model.Communication$selectedMenuPath$1
            @Override // kotlin.jvm.functions.Function1
            public final CharSequence invoke(CommunicationMenu communicationMenu) {
                CommunicationMenu it = communicationMenu;
                Intrinsics.checkNotNullParameter(it, "it");
                String strB = it.b();
                return strB == null ? "" : strB;
            }
        }, 30, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList] */
    public final boolean j() {
        ?? EmptyList;
        CommunicationFeature communicationFeature;
        List<String> list = this.rawFeatures;
        if (list != null) {
            EmptyList = new ArrayList();
            for (String value : list) {
                CommunicationFeature.b.getClass();
                Intrinsics.checkNotNullParameter(value, "value");
                CommunicationFeature[] communicationFeatureArrValues = CommunicationFeature.values();
                int length = communicationFeatureArrValues.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        communicationFeature = null;
                        break;
                    }
                    communicationFeature = communicationFeatureArrValues[i];
                    if (Intrinsics.areEqual(communicationFeature.a, value)) {
                        break;
                    }
                    i++;
                }
                if (communicationFeature != null) {
                    EmptyList.add(communicationFeature);
                }
            }
        } else {
            EmptyList = CollectionsKt.emptyList();
        }
        return EmptyList.contains(CommunicationFeature.COBROWSE);
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Boolean getSurveyEnabled() {
        return this.surveyEnabled;
    }

    public abstract String l();

    /* JADX INFO: renamed from: m, reason: from getter */
    public final VirtualAgent getVirtualAgent() {
        return this.virtualAgent;
    }

    public final void a(int i) {
        this.id = i;
    }

    public final void a(Communication communication) {
        Object next;
        Intrinsics.checkNotNullParameter(communication, "communication");
        this.id = communication.id;
        this.endUser = communication.endUser;
        this.agent = communication.agent;
        this.menus = communication.menus;
        this.rawFeatures = communication.rawFeatures;
        VirtualAgent virtualAgent = this.virtualAgent;
        if (virtualAgent == null) {
            Iterator<T> it = this.virtualAgents.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((VirtualAgent) next).getStatus(), "connected"));
            virtualAgent = (VirtualAgent) next;
        }
        this.virtualAgent = virtualAgent;
    }
}
