package co.ujet.android.service.common;

import co.ujet.android.commons.domain.agent.Agent;
import co.ujet.android.data.model.Call;
import co.ujet.android.data.model.Communication;
import co.ujet.android.data.model.UjetAgent;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lco/ujet/android/service/common/AgentManager;", "Lco/ujet/android/service/common/JoinedAgentRepository;", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nAgentManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AgentManager.kt\nco/ujet/android/service/common/AgentManager\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,124:1\n535#2:125\n520#2,6:126\n126#3:132\n153#3,3:133\n1611#4,9:136\n1863#4:145\n1864#4:147\n1620#4:148\n1#5:146\n1#5:149\n*S KotlinDebug\n*F\n+ 1 AgentManager.kt\nco/ujet/android/service/common/AgentManager\n*L\n71#1:125\n71#1:126,6\n74#1:132\n74#1:133,3\n83#1:136,9\n83#1:145\n83#1:147\n83#1:148\n83#1:146\n*E\n"})
public final class AgentManager implements JoinedAgentRepository {
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final ArrayList c = new ArrayList();

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lco/ujet/android/service/common/AgentManager$Companion;", "", "", "AGENT_STATUS_JOINED", "I", "AGENT_STATUS_LEFT", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    public final Agent a(Communication communication) {
        Intrinsics.checkNotNullParameter(communication, "communication");
        Agent agent = communication.getAgent();
        if (agent == null || a(agent.getId()) != 1) {
            List listC = c();
            if (!listC.isEmpty()) {
                agent = (Agent) listC.get(listC.size() - 1);
            }
        }
        return agent == null ? communication.getVirtualAgent() : agent;
    }

    @Override // co.ujet.android.service.common.JoinedAgentRepository
    public final ArrayList b() {
        ArrayList<UjetAgent> arrayList = this.c;
        ArrayList arrayList2 = new ArrayList();
        for (UjetAgent ujetAgent : arrayList) {
            Agent agent = Intrinsics.areEqual(ujetAgent.getStatus(), "connected") ? ujetAgent.getAgent() : null;
            if (agent != null) {
                arrayList2.add(agent);
            }
        }
        return arrayList2;
    }

    public final List c() {
        HashMap map = this.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            int iA = a(((Agent) entry.getValue()).getId());
            if (iA == 0 || iA == 1) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add((Agent) ((Map.Entry) it.next()).getValue());
        }
        List mutableList = CollectionsKt.toMutableList(arrayList);
        final AgentManager$getJoinedAgents$3$1 agentManager$getJoinedAgents$3$1 = new Function2<Agent, Agent, Integer>() { // from class: co.ujet.android.service.common.AgentManager$getJoinedAgents$3$1
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(Intrinsics.compare(((Agent) obj).getJoinTime(), ((Agent) obj2).getJoinTime()));
            }
        };
        CollectionsKt.sortWith(mutableList, new Comparator() { // from class: co.ujet.android.service.common.AgentManager$$ExternalSyntheticLambda0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return AgentManager.a(agentManager$getJoinedAgents$3$1, obj, obj2);
            }
        });
        return mutableList;
    }

    public final void b(int i) {
        a("user-" + i);
    }

    public static Agent a(Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        List participants = call.getParticipants();
        Agent agent = (participants == null || participants.size() <= 0) ? null : ((UjetAgent) participants.get(participants.size() - 1)).getAgent();
        return agent == null ? call.getVirtualAgent() : agent;
    }

    public final void b(Agent agent) {
        Intrinsics.checkNotNullParameter(agent, "agent");
        String str = "user-" + agent.getId();
        Agent agent2 = (Agent) this.a.get(str);
        Integer num = (Integer) this.b.get(str);
        if (num == null) {
            num = 1;
        }
        int iIntValue = num.intValue();
        agent.setJoinTime((agent2 == null || 1 != iIntValue) ? System.currentTimeMillis() : agent2.getJoinTime());
        this.a.put(str, agent);
        this.b.put(str, Integer.valueOf(iIntValue));
    }

    public static final int a(Function2 function2, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(function2, "$tmp0");
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    public final int a(int i) {
        Integer num = (Integer) this.b.get("user-" + i);
        if (num == null) {
            num = 0;
        }
        return num.intValue();
    }

    @Override // co.ujet.android.service.common.JoinedAgentRepository
    public final boolean a() {
        Object next;
        Boolean hold;
        if (b().isEmpty()) {
            Iterator it = this.c.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                UjetAgent ujetAgent = (UjetAgent) next;
                if (Intrinsics.areEqual(ujetAgent.getStatus(), "connected") && Intrinsics.areEqual(ujetAgent.getType(), "end_user")) {
                    break;
                }
            }
            UjetAgent ujetAgent2 = (UjetAgent) next;
            if ((ujetAgent2 == null || (hold = ujetAgent2.getHold()) == null) ? false : hold.booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public final void a(Agent agent) {
        Intrinsics.checkNotNullParameter(agent, "agent");
        String str = "user-" + agent.getId();
        Intrinsics.checkNotNullParameter(str, "identity");
        this.b.put(str, 1);
    }

    public final void a(String str) {
        Intrinsics.checkNotNullParameter(str, "identity");
        this.b.put(str, 2);
    }
}
