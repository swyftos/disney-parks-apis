package com.yasirkula.unity;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.ComponentName;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.tracing.Trace;
import com.unity3d.player.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Instrumented
public class NativeShareCustomShareDialog extends DialogFragment implements TraceFieldInterface {
    public Trace _nr_trace;
    private boolean sentShareResult;

    private static class CustomShareDialogAdapter extends ArrayAdapter<ResolveInfo> {
        private PackageManager packageManager;
        private Activity unityActivity;

        private static class ViewHolder {
            private final ImageView icon;
            private final TextView label;

            public ViewHolder(TextView textView, ImageView imageView) {
                this.label = textView;
                this.icon = imageView;
            }
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = this.unityActivity.getLayoutInflater().inflate(R.layout.native_share_grid_element, viewGroup, false);
                view.setTag(new ViewHolder((TextView) view.findViewById(R.id.native_share_app_name), (ImageView) view.findViewById(R.id.native_share_app_icon)));
            }
            ResolveInfo resolveInfo = (ResolveInfo) getItem(i);
            ViewHolder viewHolder = (ViewHolder) view.getTag();
            viewHolder.label.setText(resolveInfo.loadLabel(this.packageManager));
            viewHolder.icon.setImageDrawable(resolveInfo.loadIcon(this.packageManager));
            return view;
        }

        private CustomShareDialogAdapter(Activity activity, List<ResolveInfo> list) {
            super(activity, R.layout.native_share_grid_element, list);
            this.unityActivity = activity;
            this.packageManager = activity.getPackageManager();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void StartTargetActivity(Intent intent, ActivityInfo activityInfo) {
        ComponentName componentName = new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name);
        String strFlattenToString = componentName.flattenToString();
        LogInstrumentation.d("Unity", "Shared on app: " + strFlattenToString);
        NativeShare.shareResultReceiver.OnShareCompleted(1, strFlattenToString);
        this.sentShareResult = true;
        intent.setFlags(268435456);
        intent.setComponent(componentName);
        startActivity(intent);
    }

    @Override // android.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        ArrayList arrayList = new ArrayList();
        final Intent intentCreateIntentFromBundle = NativeShare.CreateIntentFromBundle(getActivity(), getArguments(), arrayList);
        String string = getArguments().getString(NativeShareFragment.TITLE_ID);
        ArrayList<String> stringArrayList = getArguments().getStringArrayList(NativeShareFragment.TARGET_PACKAGE_ID);
        ArrayList<String> stringArrayList2 = getArguments().getStringArrayList(NativeShareFragment.TARGET_CLASS_ID);
        PackageManager packageManager = getActivity().getPackageManager();
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intentCreateIntentFromBundle, 65536);
        if (arrayList.size() > 0) {
            NativeShare.GrantURIPermissionsToShareIntentTargets(getActivity(), listQueryIntentActivities, arrayList);
        }
        if (stringArrayList.size() > 1) {
            for (int size = listQueryIntentActivities.size() - 1; size >= 0; size--) {
                ActivityInfo activityInfo = listQueryIntentActivities.get(size).activityInfo;
                String str = activityInfo.applicationInfo.packageName;
                String str2 = activityInfo.name;
                int size2 = stringArrayList.size() - 1;
                while (true) {
                    if (size2 < 0) {
                        listQueryIntentActivities.remove(size);
                        break;
                    }
                    if (str.equals(stringArrayList.get(size2)) && (stringArrayList2.get(size2).length() == 0 || str2.equals(stringArrayList2.get(size2)))) {
                        break;
                    }
                    size2--;
                }
            }
        }
        if (listQueryIntentActivities.size() == 0) {
            return new AlertDialog.Builder(getActivity()).setTitle(string).setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() { // from class: com.yasirkula.unity.NativeShareCustomShareDialog.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    NativeShareCustomShareDialog.this.dismiss();
                }
            }).setMessage("No apps can perform this action.").create();
        }
        if (listQueryIntentActivities.size() == 1) {
            StartTargetActivity(intentCreateIntentFromBundle, listQueryIntentActivities.get(0).activityInfo);
            dismiss();
        } else {
            Collections.sort(listQueryIntentActivities, new ResolveInfo.DisplayNameComparator(packageManager));
        }
        final CustomShareDialogAdapter customShareDialogAdapter = new CustomShareDialogAdapter(getActivity(), listQueryIntentActivities);
        View viewInflate = getActivity().getLayoutInflater().inflate(R.layout.native_share_grid_view, (ViewGroup) null);
        GridView gridView = (GridView) viewInflate.findViewById(R.id.native_share_grid_view_holder);
        gridView.setAdapter((ListAdapter) customShareDialogAdapter);
        gridView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.yasirkula.unity.NativeShareCustomShareDialog.2
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                NativeShareCustomShareDialog.this.StartTargetActivity(intentCreateIntentFromBundle, ((ResolveInfo) customShareDialogAdapter.getItem(i)).activityInfo);
                NativeShareCustomShareDialog.this.dismiss();
            }
        });
        return new AlertDialog.Builder(getActivity()).setTitle(string).setNegativeButton(android.R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.yasirkula.unity.NativeShareCustomShareDialog.3
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                NativeShareCustomShareDialog.this.dismiss();
            }
        }).setView(viewInflate).create();
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (this.sentShareResult) {
            return;
        }
        this.sentShareResult = true;
        NativeShare.shareResultReceiver.OnShareCompleted(2, "");
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        LogInstrumentation.d("Unity", "Dismissed custom share dialog");
        if (!this.sentShareResult) {
            this.sentShareResult = true;
            NativeShare.shareResultReceiver.OnShareCompleted(2, "");
        }
        Activity activity = getActivity();
        if (activity == null || !(activity instanceof NativeShareCustomShareDialogActivity)) {
            return;
        }
        activity.finish();
    }

    @Override // android.app.Fragment
    public void onPause() {
        super.onPause();
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.DialogFragment, android.app.Fragment
    public void onStart() {
        super.onStart();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.DialogFragment, android.app.Fragment
    public void onStop() {
        super.onStop();
    }
}
