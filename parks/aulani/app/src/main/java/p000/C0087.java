package p000;

import com.assaabloy.mobilekeys.endpointApi.dto.AkeCommand;
import com.assaabloy.mobilekeys.endpointApi.dto.Personalize;
import com.assaabloy.mobilekeys.endpointApi.dto.PollForMoreData;
import com.assaabloy.mobilekeys.endpointApi.dto.RunCdmSession;
import com.assaabloy.mobilekeys.endpointApi.dto.SetupCommand;
import com.assaabloy.mobilekeys.endpointApi.dto.SetupCommandType;
import com.google.gson.Gson;
import com.google.gson.JsonParser;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ήςήήςήή, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0087 {

    /* JADX INFO: renamed from: В04120412В04120412В, reason: contains not printable characters */
    private static final Map<SetupCommandType, Class<? extends SetupCommand>> f4180412041204120412;

    /* JADX INFO: renamed from: ВВ0412В04120412В, reason: contains not printable characters */
    private static final String f419041204120412 = C0441.m1559040F040F040F("BMJI<H=,PF:", (char) (C0420.m1522046D046D() ^ 831683023), (char) (C0421.m1523046D046D046D046D() ^ (-2116079834)));

    static {
        HashMap map = new HashMap();
        f4180412041204120412 = map;
        map.put(SetupCommandType.PERSONALIZE, Personalize.class);
        map.put(SetupCommandType.CDM, RunCdmSession.class);
        map.put(SetupCommandType.POLL, PollForMoreData.class);
        map.put(SetupCommandType.AKE, AkeCommand.class);
    }

    private C0087() {
    }

    /* JADX INFO: renamed from: Ё04010401ЁЁ0401Ё, reason: contains not printable characters */
    public static SetupCommand m636040104010401(String str) {
        SetupCommandType setupCommandTypeM63704010401 = m63704010401(str);
        Class<? extends SetupCommand> cls = f4180412041204120412.get(setupCommandTypeM63704010401);
        if (cls == null) {
            throw new IllegalArgumentException(C0441.m1559040F040F040F("\u0012=:9,8-g;?5)b004^+\u001e,+\u001f\u001dW+%T\u0015R%\u0016$$\u001eL\u000f\u001a\u0017\u0016\t\u0015\nD\u0007\u000f\u0003\u0014\u0013X=", (char) (C0419.m1520046D046D046D() ^ 402053507), (char) (C0419.m1520046D046D046D() ^ 402053592)) + setupCommandTypeM63704010401);
        }
        Gson gson = new Gson();
        return (SetupCommand) (!(gson instanceof Gson) ? gson.fromJson(str, cls) : GsonInstrumentation.fromJson(gson, str, cls));
    }

    /* JADX INFO: renamed from: ЁЁ0401ЁЁ0401Ё, reason: contains not printable characters */
    private static SetupCommandType m63704010401(String str) {
        return SetupCommandType.valueOf(new JsonParser().parse(str).getAsJsonObject().get(C0441.m1557040F040F040F040F("LYXYN\\SDjbX", (char) (C0418.m1516046D046D046D() ^ 1672317472), (char) (C0420.m1522046D046D() ^ 831682859), (char) (C0418.m1516046D046D046D() ^ 1672317488))).getAsString());
    }
}
