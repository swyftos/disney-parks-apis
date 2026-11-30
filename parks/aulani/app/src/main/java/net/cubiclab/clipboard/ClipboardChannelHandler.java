package net.cubiclab.clipboard;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.tika.mime.MimeTypes;
import org.bouncycastle.i18n.TextBundle;
import org.mozilla.classfile.ByteCode;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class ClipboardChannelHandler implements MethodChannel.MethodCallHandler, EventChannel.StreamHandler {
    private ClipboardManager.OnPrimaryClipChangedListener clipboardChangeListener;
    private final ClipboardManager clipboardManager;
    private final Context context;
    private EventChannel.EventSink eventSink;

    public ClipboardChannelHandler(Context context) {
        this.context = context;
        this.clipboardManager = (ClipboardManager) context.getSystemService("clipboard");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        String str = methodCall.method;
        str.hashCode();
        byte b = 1;
        switch (str.hashCode()) {
            case -1473678171:
                b = !str.equals("copyMultiple") ? (byte) -1 : (byte) 0;
                break;
            case -1029400035:
                if (!str.equals("getContentType")) {
                    b = -1;
                }
                break;
            case -542592438:
                b = !str.equals("startMonitoring") ? (byte) -1 : (byte) 2;
                break;
            case -428041151:
                b = !str.equals("getDataSize") ? (byte) -1 : (byte) 3;
                break;
            case -380899862:
                b = !str.equals("stopMonitoring") ? (byte) -1 : (byte) 4;
                break;
            case -33188900:
                b = !str.equals("pasteRichText") ? (byte) -1 : (byte) 5;
                break;
            case 3059573:
                b = !str.equals("copy") ? (byte) -1 : (byte) 6;
                break;
            case 94746189:
                b = !str.equals("clear") ? (byte) -1 : (byte) 7;
                break;
            case 106438291:
                b = !str.equals("paste") ? (byte) -1 : (byte) 8;
                break;
            case 615916222:
                b = !str.equals("copyRichText") ? (byte) -1 : (byte) 9;
                break;
            case 696457572:
                b = !str.equals("hasData") ? (byte) -1 : (byte) 10;
                break;
            case 1485138662:
                b = !str.equals("copyImage") ? (byte) -1 : ByteCode.T_LONG;
                break;
            case 1629142664:
                b = !str.equals("pasteImage") ? (byte) -1 : (byte) 12;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                handleCopyMultiple(methodCall, result);
                break;
            case 1:
                handleGetContentType(methodCall, result);
                break;
            case 2:
                startMonitoring();
                result.success(true);
                break;
            case 3:
                handleGetDataSize(methodCall, result);
                break;
            case 4:
                stopMonitoring();
                result.success(true);
                break;
            case 5:
                handlePasteRichText(methodCall, result);
                break;
            case 6:
                handleCopy(methodCall, result);
                break;
            case 7:
                handleClear(methodCall, result);
                break;
            case 8:
                handlePaste(methodCall, result);
                break;
            case 9:
                handleCopyRichText(methodCall, result);
                break;
            case 10:
                handleHasData(methodCall, result);
                break;
            case 11:
                handleCopyImage(methodCall, result);
                break;
            case 12:
                handlePasteImage(methodCall, result);
                break;
            default:
                result.notImplemented();
                break;
        }
    }

    private void handleCopy(MethodCall methodCall, MethodChannel.Result result) {
        String str = (String) methodCall.argument(TextBundle.TEXT_ENTRY);
        if (str == null || str.isEmpty()) {
            result.error("EMPTY_TEXT", "Text cannot be empty", (Object) null);
            return;
        }
        try {
            this.clipboardManager.setPrimaryClip(ClipData.newPlainText(TextBundle.TEXT_ENTRY, str));
            result.success(true);
        } catch (Exception e) {
            result.error("COPY_ERROR", e.getMessage(), (Object) null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x003e  */
    /* JADX WARN: Code duplicated, block: B:22:0x003f  */
    private void handleCopyRichText(MethodCall methodCall, MethodChannel.Result result) {
        String str = (String) methodCall.argument(TextBundle.TEXT_ENTRY);
        String str2 = (String) methodCall.argument("html");
        if ((str == null || str.isEmpty()) && (str2 == null || str2.isEmpty())) {
            result.error("EMPTY_CONTENT", "Either text or html must be provided", (Object) null);
            return;
        }
        if (str2 == null) {
            if (str != null) {
                str = "";
            }
            this.clipboardManager.setPrimaryClip(ClipData.newPlainText(TextBundle.TEXT_ENTRY, str));
        } else {
            try {
                if (!str2.isEmpty()) {
                    if (str == null) {
                        str = "";
                    }
                    this.clipboardManager.setPrimaryClip(ClipData.newHtmlText("html", str, str2));
                } else {
                    if (str != null) {
                        str = "";
                    }
                    this.clipboardManager.setPrimaryClip(ClipData.newPlainText(TextBundle.TEXT_ENTRY, str));
                }
            } catch (Exception e) {
                result.error("COPY_RICH_ERROR", e.getMessage(), (Object) null);
                return;
            }
        }
        result.success(true);
    }

    private void handleCopyMultiple(MethodCall methodCall, MethodChannel.Result result) {
        Uri uriInsertImageToMediaStore;
        Map map = (Map) methodCall.argument("formats");
        if (map == null || map.isEmpty()) {
            result.error("EMPTY_FORMATS", "At least one format must be provided", (Object) null);
            return;
        }
        try {
            String string = map.get(MimeTypes.PLAIN_TEXT) != null ? map.get(MimeTypes.PLAIN_TEXT).toString() : "";
            String string2 = map.get("text/html") != null ? map.get("text/html").toString() : null;
            List list = map.get("image/png") instanceof List ? (List) map.get("image/png") : null;
            if (list != null && !list.isEmpty()) {
                int size = list.size();
                byte[] bArr = new byte[size];
                for (int i = 0; i < list.size(); i++) {
                    bArr[i] = ((Integer) list.get(i)).byteValue();
                }
                Bitmap bitmapDecodeByteArray = BitmapFactoryInstrumentation.decodeByteArray(bArr, 0, size);
                if (bitmapDecodeByteArray != null && (uriInsertImageToMediaStore = insertImageToMediaStore(bitmapDecodeByteArray)) != null) {
                    ClipData clipDataNewUri = ClipData.newUri(this.context.getContentResolver(), "image", uriInsertImageToMediaStore);
                    if (string != null && !string.isEmpty()) {
                        clipDataNewUri.addItem(new ClipData.Item(string));
                    }
                    this.clipboardManager.setPrimaryClip(clipDataNewUri);
                    result.success(true);
                    return;
                }
            }
            if (string2 != null && !string2.isEmpty()) {
                this.clipboardManager.setPrimaryClip(ClipData.newHtmlText("html", string, string2));
            } else if (string != null && !string.isEmpty()) {
                this.clipboardManager.setPrimaryClip(ClipData.newPlainText(TextBundle.TEXT_ENTRY, string));
            }
            result.success(true);
        } catch (Exception e) {
            result.error("COPY_MULTIPLE_ERROR", e.getMessage(), (Object) null);
        }
    }

    private void handleCopyImage(MethodCall methodCall, MethodChannel.Result result) {
        List list = (List) methodCall.argument("imageBytes");
        if (list == null || list.isEmpty()) {
            result.error("EMPTY_IMAGE", "Image bytes cannot be empty", (Object) null);
            return;
        }
        try {
            int size = list.size();
            byte[] bArr = new byte[size];
            for (int i = 0; i < list.size(); i++) {
                bArr[i] = ((Integer) list.get(i)).byteValue();
            }
            Bitmap bitmapDecodeByteArray = BitmapFactoryInstrumentation.decodeByteArray(bArr, 0, size);
            if (bitmapDecodeByteArray == null) {
                result.error("INVALID_IMAGE", "Failed to decode image", (Object) null);
                return;
            }
            Uri uriInsertImageToMediaStore = insertImageToMediaStore(bitmapDecodeByteArray);
            if (uriInsertImageToMediaStore == null) {
                result.error("SAVE_ERROR", "Failed to save image to MediaStore", (Object) null);
                return;
            }
            this.clipboardManager.setPrimaryClip(ClipData.newUri(this.context.getContentResolver(), "image", uriInsertImageToMediaStore));
            result.success(true);
        } catch (Exception e) {
            result.error("COPY_IMAGE_ERROR", "Failed to copy image: " + e.getMessage(), (Object) null);
        }
    }

    private Uri insertImageToMediaStore(Bitmap bitmap) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", "clipboard_image_" + System.currentTimeMillis() + ".png");
            contentValues.put("mime_type", "image/png");
            contentValues.put("relative_path", Environment.DIRECTORY_PICTURES);
            contentValues.put("is_pending", (Integer) 1);
            Uri uriInsert = this.context.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
            if (uriInsert == null) {
                return null;
            }
            try {
                OutputStream outputStreamOpenOutputStream = this.context.getContentResolver().openOutputStream(uriInsert);
                if (outputStreamOpenOutputStream == null) {
                    return null;
                }
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, outputStreamOpenOutputStream);
                outputStreamOpenOutputStream.close();
                contentValues.clear();
                contentValues.put("is_pending", (Integer) 0);
                this.context.getContentResolver().update(uriInsert, contentValues, null, null);
                return uriInsert;
            } catch (Exception unused) {
                this.context.getContentResolver().delete(uriInsert, null, null);
            }
        } catch (Exception unused2) {
        }
        return null;
    }

    private void handlePaste(MethodCall methodCall, MethodChannel.Result result) {
        String string;
        try {
            ClipData primaryClip = this.clipboardManager.getPrimaryClip();
            if (primaryClip != null && primaryClip.getItemCount() > 0) {
                string = primaryClip.getItemAt(0).getText().toString();
            } else {
                string = "";
            }
            HashMap map = new HashMap();
            map.put(TextBundle.TEXT_ENTRY, string);
            result.success(map);
        } catch (Exception e) {
            result.error("PASTE_ERROR", e.getMessage(), (Object) null);
        }
    }

    private void handlePasteRichText(MethodCall methodCall, MethodChannel.Result result) {
        try {
            ClipData primaryClip = this.clipboardManager.getPrimaryClip();
            ClipData.Item itemAt = (primaryClip == null || primaryClip.getItemCount() <= 0) ? null : primaryClip.getItemAt(0);
            String string = (itemAt == null || itemAt.getText() == null) ? "" : itemAt.getText().toString();
            String htmlText = itemAt != null ? itemAt.getHtmlText() : null;
            List<Integer> imageFromClipboard = getImageFromClipboard(itemAt);
            HashMap map = new HashMap();
            map.put(TextBundle.TEXT_ENTRY, string);
            map.put("html", htmlText);
            map.put("imageBytes", imageFromClipboard);
            map.put("timestamp", Long.valueOf(System.currentTimeMillis()));
            result.success(map);
        } catch (Exception e) {
            result.error("PASTE_RICH_ERROR", e.getMessage(), (Object) null);
        }
    }

    private void handlePasteImage(MethodCall methodCall, MethodChannel.Result result) {
        try {
            ClipData primaryClip = this.clipboardManager.getPrimaryClip();
            List<Integer> imageFromClipboard = getImageFromClipboard((primaryClip == null || primaryClip.getItemCount() <= 0) ? null : primaryClip.getItemAt(0));
            HashMap map = new HashMap();
            map.put("imageBytes", imageFromClipboard);
            result.success(map);
        } catch (Exception e) {
            result.error("PASTE_IMAGE_ERROR", e.getMessage(), (Object) null);
        }
    }

    private void handleGetContentType(MethodCall methodCall, MethodChannel.Result result) {
        result.success("unknown");
    }

    private void handleHasData(MethodCall methodCall, MethodChannel.Result result) {
        result.success(false);
    }

    private void handleClear(MethodCall methodCall, MethodChannel.Result result) {
        try {
            this.clipboardManager.clearPrimaryClip();
            result.success(true);
        } catch (Exception e) {
            result.error("CLEAR_ERROR", e.getMessage(), (Object) null);
        }
    }

    private void handleGetDataSize(MethodCall methodCall, MethodChannel.Result result) {
        result.success(0);
    }

    private List<Integer> getImageFromClipboard(ClipData.Item item) {
        InputStream inputStreamOpenInputStream;
        if (item != null && item.getUri() != null) {
            try {
                ContentResolver contentResolver = this.context.getContentResolver();
                String type = contentResolver.getType(item.getUri());
                if (type == null || !type.startsWith("image/") || (inputStreamOpenInputStream = contentResolver.openInputStream(item.getUri())) == null) {
                    return null;
                }
                Bitmap bitmapDecodeStream = BitmapFactoryInstrumentation.decodeStream(inputStreamOpenInputStream);
                inputStreamOpenInputStream.close();
                if (bitmapDecodeStream == null) {
                    return null;
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmapDecodeStream.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                ArrayList arrayList = new ArrayList();
                for (byte b : byteArray) {
                    arrayList.add(Integer.valueOf(b & 255));
                }
                return arrayList;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public void onListen(Object obj, EventChannel.EventSink eventSink) {
        this.eventSink = eventSink;
        startMonitoring();
    }

    public void onCancel(Object obj) {
        this.eventSink = null;
        stopMonitoring();
    }

    private void startMonitoring() {
        if (this.clipboardChangeListener != null) {
            return;
        }
        ClipboardManager.OnPrimaryClipChangedListener onPrimaryClipChangedListener = new ClipboardManager.OnPrimaryClipChangedListener() { // from class: net.cubiclab.clipboard.ClipboardChannelHandler$$ExternalSyntheticLambda0
            @Override // android.content.ClipboardManager.OnPrimaryClipChangedListener
            public final void onPrimaryClipChanged() {
                this.f$0.lambda$startMonitoring$0();
            }
        };
        this.clipboardChangeListener = onPrimaryClipChangedListener;
        this.clipboardManager.addPrimaryClipChangedListener(onPrimaryClipChangedListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startMonitoring$0() {
        String string;
        if (this.eventSink != null) {
            try {
                ClipData primaryClip = this.clipboardManager.getPrimaryClip();
                ClipData.Item itemAt = (primaryClip == null || primaryClip.getItemCount() <= 0) ? null : primaryClip.getItemAt(0);
                if (itemAt != null && itemAt.getText() != null) {
                    string = itemAt.getText().toString();
                } else {
                    string = "";
                }
                String htmlText = itemAt != null ? itemAt.getHtmlText() : null;
                HashMap map = new HashMap();
                map.put(TextBundle.TEXT_ENTRY, string);
                map.put("html", htmlText);
                map.put("timestamp", Long.valueOf(System.currentTimeMillis()));
                this.eventSink.success(map);
            } catch (Exception unused) {
            }
        }
    }

    private void stopMonitoring() {
        ClipboardManager.OnPrimaryClipChangedListener onPrimaryClipChangedListener = this.clipboardChangeListener;
        if (onPrimaryClipChangedListener != null) {
            this.clipboardManager.removePrimaryClipChangedListener(onPrimaryClipChangedListener);
            this.clipboardChangeListener = null;
        }
    }
}
