package p000;

import com.assaabloy.mobilekeys.api.internal.readback.Apdus;
import com.assaabloy.mobilekeys.api.internal.readback.Open;
import com.assaabloy.mobilekeys.api.session.ReaderSession;
import com.assaabloy.mobilekeys.api.session.SessionBase;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.ApduResult;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.util.SeosConstants;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όϕϕϕόόό, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0542 {

    /* JADX INFO: renamed from: щ04490449щ04490449щ, reason: contains not printable characters */
    private final String f25450449044904490449;

    /* JADX INFO: renamed from: щ0449щщ04490449щ, reason: contains not printable characters */
    private final C0514 f2546044904490449;

    /* JADX INFO: renamed from: щщ0449щ04490449щ, reason: contains not printable characters */
    private final String f2547044904490449;

    /* JADX INFO: renamed from: щщщ044904490449щ, reason: contains not printable characters */
    private InterfaceC0605 f2548044904490449 = new C0586();

    public C0542(C0514 c0514, String str, String str2) {
        this.f2546044904490449 = c0514;
        this.f2547044904490449 = str;
        this.f25450449044904490449 = str2;
    }

    /* JADX INFO: renamed from: Ѭ046C046CѬ046C046CѬ, reason: contains not printable characters */
    private List<String> m2109046C046C046C046C(ReaderSession readerSession, List<String> list) {
        ApduResult apduResultProcess;
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            ApduCommand hexString = ApduCommand.parseHexString(it.next());
            while (true) {
                apduResultProcess = readerSession.process(hexString);
                arrayList.add(apduResultProcess.toHexString());
                if (!apduResultProcess.isMoreDataStatus()) {
                    break;
                }
                hexString = SeosApduFactory.getResponseCommand(apduResultProcess.status());
            }
            if (!apduResultProcess.isValidStatus()) {
                break;
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: Ѭ046CѬ046C046C046CѬ, reason: contains not printable characters */
    public void m2110046C046C046C046C(InterfaceC0605 interfaceC0605) {
        this.f2548044904490449 = interfaceC0605;
    }

    /* JADX INFO: renamed from: ѬѬѬ046C046C046CѬ, reason: contains not printable characters */
    public void m2111046C046C046C(String str) throws Throwable {
        String json;
        Object objFromJson;
        String json2;
        Object objFromJson2;
        SessionBase sessionBase = null;
        try {
            Gson gson = new Gson();
            Open open = new Open(this.f2547044904490449, this.f25450449044904490449);
            if (gson instanceof Gson) {
                json = GsonInstrumentation.toJson(gson, open);
            } else {
                json = gson.toJson(open);
            }
            C0578 c0578Mo2264040A040A040A040A040A = this.f2548044904490449.mo2264040A040A040A040A040A(str, json, InterfaceC0605.EnumC0606.f2730043F043F, null);
            if (!c0578Mo2264040A040A040A040A040A.m2253046C()) {
                throw new C0527(C0441.m1559040F040F040F("P]^[,\u007fs\u0001\u0006v\u0006\b4z\t\n\b\fT;", (char) (C0419.m1520046D046D046D() ^ 402053587), (char) (C0419.m1520046D046D046D() ^ 402053593)) + c0578Mo2264040A040A040A040A040A.m2251046C046C());
            }
            Gson gson2 = new Gson();
            String strM2252046C = c0578Mo2264040A040A040A040A040A.m2252046C();
            if (gson2 instanceof Gson) {
                objFromJson = GsonInstrumentation.fromJson(gson2, strM2252046C, Apdus.class);
            } else {
                objFromJson = gson2.fromJson(strM2252046C, Apdus.class);
            }
            Apdus apdus = (Apdus) objFromJson;
            if (!apdus.getReadbackApdus().isEmpty()) {
                SessionBase sessionBaseM1979046C046C046C = this.f2546044904490449.m1979046C046C046C(SeosConstants.getSeosAppletAid(), false);
                while (!apdus.getReadbackApdus().isEmpty()) {
                    try {
                        List<String> listM2109046C046C046C046C = m2109046C046C046C046C(sessionBaseM1979046C046C046C, apdus.getReadbackApdus());
                        Gson gson3 = new Gson();
                        Apdus apdus2 = new Apdus(apdus.getSessionId(), listM2109046C046C046C046C);
                        if (gson3 instanceof Gson) {
                            json2 = GsonInstrumentation.toJson(gson3, apdus2);
                        } else {
                            json2 = gson3.toJson(apdus2);
                        }
                        C0578 c0578Mo2264040A040A040A040A040A2 = this.f2548044904490449.mo2264040A040A040A040A040A(str, json2, InterfaceC0605.EnumC0606.f2728043F043F043F, null);
                        if (!c0578Mo2264040A040A040A040A040A2.m2253046C()) {
                            throw new C0527(C0441.m1559040F040F040F("%0/*xJ<GJ9FFp5A@<>\u0005i", (char) (C0421.m1523046D046D046D046D() ^ (-2116079756)), (char) (C0418.m1516046D046D046D() ^ 1672317495)) + c0578Mo2264040A040A040A040A040A2.m2251046C046C());
                        }
                        Gson gson4 = new Gson();
                        String strM2252046C2 = c0578Mo2264040A040A040A040A040A2.m2252046C();
                        if (gson4 instanceof Gson) {
                            objFromJson2 = GsonInstrumentation.fromJson(gson4, strM2252046C2, Apdus.class);
                        } else {
                            objFromJson2 = gson4.fromJson(strM2252046C2, Apdus.class);
                        }
                        apdus = (Apdus) objFromJson2;
                    } catch (Throwable th) {
                        th = th;
                        sessionBase = sessionBaseM1979046C046C046C;
                        if (sessionBase != null) {
                            sessionBase.close();
                        }
                        throw th;
                    }
                }
                sessionBase = sessionBaseM1979046C046C046C;
            }
            if (sessionBase != null) {
                sessionBase.close();
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
