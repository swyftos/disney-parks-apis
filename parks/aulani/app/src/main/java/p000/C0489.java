package p000;

import com.assaabloy.mobilekeys.api.MobileKey;
import com.assaabloy.mobilekeys.api.MobileKeys;
import com.assaabloy.mobilekeys.api.internal.InternalErrorCode;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import com.assaabloy.mobilekeys.api.secureelement.SecureElementException;
import com.assaabloy.seos.access.Session;
import com.assaabloy.seos.access.SessionException;
import com.assaabloy.seos.access.commands.CommandResult;
import com.assaabloy.seos.access.commands.Commands;
import com.assaabloy.seos.access.domain.Metadata;
import com.assaabloy.seos.access.domain.Oid;
import com.assaabloy.seos.access.util.SeosException;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όόόόόϕό, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0489 {

    /* JADX INFO: renamed from: щщщщ044904490449, reason: contains not printable characters */
    private final C0514 f2279044904490449;

    public C0489(C0514 c0514) {
        this.f2279044904490449 = c0514;
    }

    /* JADX INFO: renamed from: Ѭ046CѬ046CѬ046C046C, reason: contains not printable characters */
    private List<MobileKey> m1872046C046C046C046C(Map<Oid, Metadata> map) {
        LinkedList linkedList = new LinkedList();
        for (Map.Entry<Oid, Metadata> entry : map.entrySet()) {
            linkedList.add(new MobileKey(entry.getKey(), entry.getValue()));
        }
        return linkedList;
    }

    /* JADX INFO: renamed from: Ѭ046CѬѬ046C046C046C, reason: contains not printable characters */
    private List<MobileKey> m1873046C046C046C046C(boolean z) throws SessionException {
        Session sessionM1975046C046C046C046C = null;
        try {
            sessionM1975046C046C046C046C = this.f2279044904490449.m1975046C046C046C046C(MobileKeys.ADMIN_SESSION_PARAMS);
            List<MobileKey> listM1872046C046C046C046C = m1872046C046C046C046C(m1874046C046C046C046C(sessionM1975046C046C046C046C, z));
            sessionM1975046C046C046C046C.close();
            return listM1872046C046C046C046C;
        } catch (Throwable th) {
            if (sessionM1975046C046C046C046C != null) {
                sessionM1975046C046C046C046C.close();
            }
            throw th;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.secureelement.SecureElementException */
    /* JADX INFO: renamed from: ѬѬ046C046CѬ046C046C, reason: contains not printable characters */
    private Map<Oid, Metadata> m1874046C046C046C046C(Session session, boolean z) throws ApiException, SecureElementException {
        try {
            CommandResult commandResultExecute = session.execute(Commands.listAdf(true, z));
            C0114.m726042A042A(commandResultExecute, C0441.m1559040F040F040F("Nlwy&rm\u0003}", (char) (C0419.m1520046D046D046D() ^ 402053412), (char) (C0419.m1520046D046D046D() ^ 402053597)));
            return (Map) commandResultExecute.responseData();
        } catch (Exception e) {
            throw new ApiException(InternalErrorCode.UNKNOWN_ERROR, e);
        } catch (SeosException e2) {
            throw new SecureElementException(C0441.m1559040F040F040F("w\u0012\u0019\u001b\u0013\u0011K\u001f\u0019H\u0014\u0010\u0019\u0019Ccef", (char) (C0418.m1516046D046D046D() ^ 1672317486), (char) (C0421.m1523046D046D046D046D() ^ (-2116079839))), e2);
        }
    }

    /* JADX INFO: renamed from: Ѭ046C046C046CѬ046C046C, reason: contains not printable characters */
    public List<MobileKey> m1875046C046C046C046C046C() throws SessionException {
        return m1873046C046C046C046C(true);
    }

    /* JADX INFO: renamed from: ѬѬѬѬ046C046C046C, reason: contains not printable characters */
    public List<MobileKey> m1876046C046C046C() throws SessionException {
        return m1873046C046C046C046C(false);
    }
}
