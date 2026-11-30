package com.yasirkula.unity;

import android.app.Fragment;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.Toast;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Instrumented
public class NativeGalleryMediaPickerFragment extends Fragment implements TraceFieldInterface {
    private static final int MEDIA_REQUEST_CODE = 987455;
    public static final String MEDIA_TYPE_ID = "NGMP_MEDIA_TYPE";
    public static final String MIME_ID = "NGMP_MIME";
    public static final String SAVE_PATH_ID = "NGMP_SAVE_PATH";
    public static final String SELECT_MULTIPLE_ID = "NGMP_MULTIPLE";
    public static final String TITLE_ID = "NGMP_TITLE";
    public static boolean preferGetContent = false;
    public static boolean showProgressbar = true;
    public static boolean tryPreserveFilenames = false;
    public static boolean useDefaultGalleryApp = false;
    public Trace _nr_trace;
    private final NativeGalleryMediaReceiver mediaReceiver;
    private String savePathDirectory;
    private String savePathFilename;
    private boolean selectMultiple;

    public NativeGalleryMediaPickerFragment() {
        this.mediaReceiver = null;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004b  */
    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    @Override // android.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        NativeGalleryMediaPickerResultFragment nativeGalleryMediaPickerResultFragment;
        if (i != MEDIA_REQUEST_CODE) {
            return;
        }
        NativeGalleryMediaReceiver nativeGalleryMediaReceiver = this.mediaReceiver;
        if (nativeGalleryMediaReceiver == null) {
            LogInstrumentation.d("Unity", "NativeGalleryMediaPickerFragment.mediaReceiver became null!");
        } else {
            if (i2 == -1 && intent != null) {
                NativeGalleryMediaPickerResultOperation nativeGalleryMediaPickerResultOperation = new NativeGalleryMediaPickerResultOperation(getActivity(), this.mediaReceiver, intent, this.selectMultiple, this.savePathDirectory, this.savePathFilename);
                if (showProgressbar) {
                    nativeGalleryMediaPickerResultFragment = new NativeGalleryMediaPickerResultFragment(nativeGalleryMediaPickerResultOperation);
                } else {
                    nativeGalleryMediaPickerResultOperation.execute();
                    nativeGalleryMediaPickerResultOperation.sendResultToUnity();
                }
                if (nativeGalleryMediaPickerResultFragment == null) {
                    getFragmentManager().beginTransaction().remove(this).commit();
                } else {
                    getFragmentManager().beginTransaction().remove(this).add(0, nativeGalleryMediaPickerResultFragment).commit();
                }
            }
            if (this.selectMultiple) {
                nativeGalleryMediaReceiver.OnMultipleMediaReceived("");
            } else {
                nativeGalleryMediaReceiver.OnMediaReceived("");
            }
        }
        nativeGalleryMediaPickerResultFragment = null;
        if (nativeGalleryMediaPickerResultFragment == null) {
            getFragmentManager().beginTransaction().remove(this).commit();
        } else {
            getFragmentManager().beginTransaction().remove(this).add(0, nativeGalleryMediaPickerResultFragment).commit();
        }
    }

    @Override // android.app.Fragment
    public void onCreate(Bundle bundle) {
        Intent intent;
        int i;
        TraceMachine.startTracing("NativeGalleryMediaPickerFragment");
        try {
            TraceMachine.enterMethod(this._nr_trace, "NativeGalleryMediaPickerFragment#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "NativeGalleryMediaPickerFragment#onCreate", (ArrayList) null);
        }
        super.onCreate(bundle);
        if (this.mediaReceiver == null) {
            onActivityResult(MEDIA_REQUEST_CODE, 0, null);
        } else {
            int i2 = getArguments().getInt(MEDIA_TYPE_ID);
            String string = getArguments().getString(MIME_ID);
            String string2 = getArguments().getString(TITLE_ID);
            this.selectMultiple = getArguments().getBoolean(SELECT_MULTIPLE_ID);
            String string3 = getArguments().getString(SAVE_PATH_ID);
            int iLastIndexOf = string3.lastIndexOf(47);
            this.savePathFilename = iLastIndexOf >= 0 ? string3.substring(iLastIndexOf + 1) : string3;
            this.savePathDirectory = iLastIndexOf > 0 ? string3.substring(0, iLastIndexOf) : getActivity().getCacheDir().getAbsolutePath();
            int i3 = i2 & 1;
            int i4 = i3 == 1 ? 1 : 0;
            int i5 = i2 & 2;
            if (i5 == 2) {
                i4++;
            }
            int i6 = i2 & 4;
            if (i6 == 4) {
                i4++;
            }
            if (preferGetContent || this.selectMultiple || i4 != 1 || i2 == 4) {
                intent = null;
            } else {
                intent = new Intent("android.intent.action.PICK");
                if (i2 == 1) {
                    intent.setDataAndType(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, string);
                } else if (i2 == 2) {
                    intent.setDataAndType(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, string);
                } else {
                    intent.setDataAndType(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, string);
                }
            }
            if (intent == null) {
                intent = new Intent(i4 > 1 ? "android.intent.action.OPEN_DOCUMENT" : "android.intent.action.GET_CONTENT");
                intent.addCategory("android.intent.category.OPENABLE");
                intent.addFlags(1);
                if (this.selectMultiple) {
                    intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                }
                if (i4 > 1) {
                    String[] strArr = new String[i4];
                    if (i3 == 1) {
                        strArr[0] = "image/*";
                        i = 1;
                    } else {
                        i = 0;
                    }
                    if (i5 == 2) {
                        strArr[i] = "video/*";
                        i++;
                    }
                    if (i6 == 4) {
                        strArr[i] = "audio/*";
                    }
                    intent.putExtra("android.intent.extra.MIME_TYPES", strArr);
                    string = "*/*";
                }
                intent.setType(string);
            }
            if (string2 != null && string2.length() > 0) {
                intent.putExtra("android.intent.extra.TITLE", string2);
            }
            try {
                if (useDefaultGalleryApp || (Build.VERSION.SDK_INT == 30 && NativeGalleryUtils.IsXiaomiOrMIUI())) {
                    startActivityForResult(intent, MEDIA_REQUEST_CODE);
                } else {
                    startActivityForResult(Intent.createChooser(intent, string2), MEDIA_REQUEST_CODE);
                }
            } catch (ActivityNotFoundException unused2) {
                Toast.makeText(getActivity(), "No apps can perform this action.", 1).show();
                onActivityResult(MEDIA_REQUEST_CODE, 0, null);
            }
        }
        TraceMachine.exitMethod();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
    }

    public NativeGalleryMediaPickerFragment(NativeGalleryMediaReceiver nativeGalleryMediaReceiver) {
        this.mediaReceiver = nativeGalleryMediaReceiver;
    }
}
