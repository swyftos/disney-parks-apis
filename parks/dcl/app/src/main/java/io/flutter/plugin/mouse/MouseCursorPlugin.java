package io.flutter.plugin.mouse;

import android.annotation.TargetApi;
import android.view.PointerIcon;
import com.couchbase.lite.internal.core.C4Constants;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.google.android.gms.location.GeofenceStatusCodes;
import io.flutter.embedding.engine.systemchannels.MouseCursorChannel;
import java.util.HashMap;
import org.jivesoftware.smackx.xdatavalidation.packet.ValidateElement;

/* JADX INFO: loaded from: classes3.dex */
@TargetApi(24)
public class MouseCursorPlugin {
    private static HashMap<String, Integer> systemCursorConstants;
    private final MouseCursorViewDelegate mView;
    private final MouseCursorChannel mouseCursorChannel;

    public interface MouseCursorViewDelegate {
        PointerIcon getSystemPointerIcon(int i);

        void setPointerIcon(PointerIcon pointerIcon);
    }

    public MouseCursorPlugin(MouseCursorViewDelegate mouseCursorViewDelegate, MouseCursorChannel mouseCursorChannel) {
        this.mView = mouseCursorViewDelegate;
        this.mouseCursorChannel = mouseCursorChannel;
        mouseCursorChannel.setMethodHandler(new MouseCursorChannel.MouseCursorMethodHandler() { // from class: io.flutter.plugin.mouse.MouseCursorPlugin.1
            @Override // io.flutter.embedding.engine.systemchannels.MouseCursorChannel.MouseCursorMethodHandler
            public void activateSystemCursor(String str) {
                MouseCursorPlugin.this.mView.setPointerIcon(MouseCursorPlugin.this.resolveSystemCursor(str));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public PointerIcon resolveSystemCursor(String str) {
        if (systemCursorConstants == null) {
            systemCursorConstants = new HashMap<String, Integer>() { // from class: io.flutter.plugin.mouse.MouseCursorPlugin.2
                private static final long serialVersionUID = 1;

                {
                    put("alias", Integer.valueOf(C4Constants.WebSocketError.MISSING_EXTENSION));
                    put("allScroll", 1013);
                    put(ValidateElement.BasicValidateElement.METHOD, 1000);
                    put("cell", 1006);
                    put("click", 1002);
                    put("contextMenu", 1001);
                    put("copy", Integer.valueOf(C4Constants.WebSocketError.CANT_FULFILL));
                    put("forbidden", 1012);
                    put("grab", 1020);
                    put("grabbing", 1021);
                    put(AnalyticsConstants.HELP, Integer.valueOf(C4Constants.WebSocketError.DATA_ERROR));
                    put("move", 1013);
                    put("none", 0);
                    put("noDrop", 1012);
                    put("precise", Integer.valueOf(C4Constants.WebSocketError.BAD_MESSAGE_FORMAT));
                    put("text", Integer.valueOf(C4Constants.WebSocketError.POLICY_ERROR));
                    put("resizeColumn", 1014);
                    Integer numValueOf = Integer.valueOf(C4Constants.WebSocketError.TLS_FAILURE);
                    put("resizeDown", numValueOf);
                    put("resizeUpLeft", 1016);
                    put("resizeDownRight", 1017);
                    put("resizeLeft", 1014);
                    put("resizeLeftRight", 1014);
                    put("resizeRight", 1014);
                    put("resizeRow", numValueOf);
                    put("resizeUp", numValueOf);
                    put("resizeUpDown", numValueOf);
                    put("resizeUpLeft", 1017);
                    put("resizeUpRight", 1016);
                    put("resizeUpLeftDownRight", 1017);
                    put("resizeUpRightDownLeft", 1016);
                    put("verticalText", Integer.valueOf(C4Constants.WebSocketError.MESSAGE_TO_BIG));
                    put("wait", Integer.valueOf(GeofenceStatusCodes.GEOFENCE_INSUFFICIENT_LOCATION_PERMISSION));
                    put("zoomIn", 1018);
                    put("zoomOut", 1019);
                }
            };
        }
        return this.mView.getSystemPointerIcon(systemCursorConstants.getOrDefault(str, 1000).intValue());
    }

    public void destroy() {
        this.mouseCursorChannel.setMethodHandler(null);
    }
}
