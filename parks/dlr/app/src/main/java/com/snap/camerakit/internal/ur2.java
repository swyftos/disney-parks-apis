package com.snap.camerakit.internal;

import android.graphics.Rect;
import com.looksery.sdk.domain.ClientInterfaceData;
import com.looksery.sdk.listener.ClientInterfaceListener;
import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ur2 implements ClientInterfaceListener {
    public final /* synthetic */ l76 a;

    public ur2(l76 l76Var) {
        this.a = l76Var;
    }

    public final Rect getRect(ClientInterfaceListener.SystemInterfaceElement systemInterfaceElement) throws Exception {
        vc0.j(systemInterfaceElement, "element");
        r90 r90Var = fu0.a;
        r90Var.a("DefaultClientInterfaceProcessor", "getRect: element=" + systemInterfaceElement, new Object[0]);
        t3 t3Var = this.a.b;
        if (systemInterfaceElement != ClientInterfaceListener.SystemInterfaceElement.SOFT_NAVIGATION_BAR) {
            throw new Exception("Unsupported system interface element " + systemInterfaceElement);
        }
        t3Var.getClass();
        o00 o00Var = o00.g;
        Rect rect = new Rect(0, 0, 0, 0);
        r90Var.a("DefaultClientInterfaceProcessor", "Detected position: %s", rect.toShortString());
        return rect;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00dd  */
    public final void requestPerformAction(String str, ClientInterfaceListener.InterfaceControl interfaceControl, ClientInterfaceListener.InterfaceAction interfaceAction, ClientInterfaceData clientInterfaceData) {
        f81 f81Var;
        yb6 yb6Var;
        f81 q8Var;
        fu0.a.a("DefaultClientInterfaceProcessor", "requestPerformAction: lensId=" + str + ", control=" + interfaceControl + ", action=" + interfaceAction + ", data=" + clientInterfaceData, new Object[0]);
        if (str == null) {
            return;
        }
        this.a.getClass();
        Object j22Var = null;
        switch (interfaceControl == null ? -1 : ih2.a[interfaceControl.ordinal()]) {
            case 1:
                if (clientInterfaceData == null) {
                    yb6Var = null;
                } else if (clientInterfaceData.mediaPickerShowVideos() && clientInterfaceData.mediaPickerShowImages()) {
                    yb6Var = yb6.ALL_MEDIAS;
                } else if (clientInterfaceData.mediaPickerShowFaces() && clientInterfaceData.mediaPickerShowVideos()) {
                    yb6Var = yb6.IMAGES_WITH_FACES_AND_VIDEOS;
                } else if (clientInterfaceData.mediaPickerShowVideos()) {
                    yb6Var = yb6.VIDEOS;
                } else if (clientInterfaceData.getImagePickerMode() == ClientInterfaceData.ImagePickerMode.Originals) {
                    yb6Var = yb6.IMAGES;
                } else {
                    ClientInterfaceData.ImagePickerMode imagePickerMode = clientInterfaceData.getImagePickerMode();
                    ClientInterfaceData.ImagePickerMode imagePickerMode2 = ClientInterfaceData.ImagePickerMode.Faces;
                    if (imagePickerMode == imagePickerMode2 && clientInterfaceData.mediaPickerShowMultipleFaces()) {
                        yb6Var = yb6.IMAGES_WITH_MULTIPLE_FACES;
                    } else if (clientInterfaceData.getImagePickerMode() == imagePickerMode2) {
                        yb6Var = yb6.IMAGES_WITH_FACES;
                    } else {
                        yb6Var = null;
                    }
                }
                if (yb6Var == null) {
                    f81Var = null;
                } else {
                    q8Var = new q8(yb6Var);
                    f81Var = q8Var;
                }
                break;
            case 2:
                f81Var = gt.a;
                break;
            case 3:
                f81Var = vd0.a;
                break;
            case 4:
                f81Var = fo0.a;
                break;
            case 5:
                f81Var = iy0.a;
                break;
            case 6:
                f81Var = cs5.a;
                break;
            case 7:
                if (clientInterfaceData == null || clientInterfaceData.getModalData() == null) {
                    f81Var = null;
                } else {
                    String headerId = clientInterfaceData.getModalData().getHeaderId();
                    String str2 = Utils.Str.EMPTY_STRING;
                    if (headerId == null) {
                        headerId = Utils.Str.EMPTY_STRING;
                    }
                    String descriptionId = clientInterfaceData.getModalData().getDescriptionId();
                    if (descriptionId != null) {
                        str2 = descriptionId;
                    }
                    q8Var = new ui(headerId, str2);
                    f81Var = q8Var;
                }
                break;
            case 8:
                f81Var = e26.a;
                break;
            case 9:
                f81Var = hi5.a;
                break;
            default:
                f81Var = null;
                break;
        }
        if (f81Var == null) {
            return;
        }
        l76 l76Var = this.a;
        tb0 tb0Var = new tb0(str);
        l76Var.getClass();
        int i = interfaceAction != null ? ih2.b[interfaceAction.ordinal()] : -1;
        if (i == 1) {
            j22Var = new j22(tb0Var, f81Var);
        } else if (i == 2) {
            j22Var = new gs1(tb0Var, f81Var);
        } else if (i == 3) {
            j22Var = new hc2(tb0Var, f81Var);
        }
        if (j22Var == null) {
            return;
        }
        this.a.c.a(j22Var);
    }

    public final void requestScreenDimmingEnabled(String str, boolean z) {
        fu0.a.a("DefaultClientInterfaceProcessor", "requestScreenDimmingEnabled: lensId=" + str + ", enabled=" + z, new Object[0]);
        if (str != null) {
            this.a.c.a(new hc2(new tb0(str), new x30(z)));
        }
    }

    public final void requestShowPopUpHint(String str, ClientInterfaceListener.InterfaceControl interfaceControl, String str2) {
        fu0.a.a("DefaultClientInterfaceProcessor", "requestShowPopUpHint: lensId=" + str + ", control=" + interfaceControl, new Object[0]);
    }
}
