package v9;

import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class m implements WebMessageBoundaryInterface {
    private static final String[] a = {"WEB_MESSAGE_ARRAY_BUFFER"};

    private static u9.c[] a(InvocationHandler[] invocationHandlerArr) {
        u9.c[] cVarArr = new u9.c[invocationHandlerArr.length];
        for (int i = 0; i < invocationHandlerArr.length; i++) {
            cVarArr[i] = new o(invocationHandlerArr[i]);
        }
        return cVarArr;
    }

    public static u9.b b(WebMessageBoundaryInterface webMessageBoundaryInterface) {
        u9.c[] cVarArrA = a(webMessageBoundaryInterface.getPorts());
        if (!r.C.c()) {
            return new u9.b(webMessageBoundaryInterface.getData(), cVarArrA);
        }
        WebMessagePayloadBoundaryInterface webMessagePayloadBoundaryInterface = (WebMessagePayloadBoundaryInterface) mo0.a.a(WebMessagePayloadBoundaryInterface.class, webMessageBoundaryInterface.getMessagePayload());
        int type = webMessagePayloadBoundaryInterface.getType();
        if (type == 0) {
            return new u9.b(webMessagePayloadBoundaryInterface.getAsString(), cVarArrA);
        }
        if (type != 1) {
            return null;
        }
        return new u9.b(webMessagePayloadBoundaryInterface.getAsArrayBuffer(), cVarArrA);
    }
}
