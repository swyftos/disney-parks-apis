package com.disney.wdpro.support.dialog;

import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.GridLayoutManager;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.views.AvenirTextView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\u0018\u0000 \u00042\u00020\u0001:\u0003\u0004\u0005\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/support/dialog/CustomDialogUtils;", "", "<init>", "()V", "Companion", "DialogEventListener", "TimeButtonClickListener", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CustomDialogUtils {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @NBSInstrumented
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J>\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000eJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J>\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000eJ\"\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\f2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0002J(\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000e¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/support/dialog/CustomDialogUtils$Companion;", "", "<init>", "()V", "showCustomDialog", "", "context", "Landroid/content/Context;", "dialogEventListener", "Lcom/disney/wdpro/support/dialog/CustomDialogUtils$DialogEventListener;", "times", "", "Lcom/disney/wdpro/support/dialog/ButtonsRecyclerViewAdapter$DilaogTimeData;", "isShowInventoryNotEnough", "", "isDefaultSelect", "getRecyclerViewWidth", "", "showBundleCustomDialog", "isAllOfferTimeSelected", "time", "selectOfferWhenNoOtherChoose", "", "view", "Landroid/view/View;", "isSingle", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final int getRecyclerViewWidth(Context context) {
            Object systemService = context.getSystemService("window");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            return (int) (((WindowManager) systemService).getDefaultDisplay().getWidth() - (context.getResources().getDimension(R.dimen.margin_normal) * 2));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean isAllOfferTimeSelected(ButtonsRecyclerViewAdapter.DilaogTimeData time, List<ButtonsRecyclerViewAdapter.DilaogTimeData> times) {
            String bundleTitle = time != null ? time.getBundleTitle() : null;
            if (times != null) {
                for (ButtonsRecyclerViewAdapter.DilaogTimeData dilaogTimeData : times) {
                    if (dilaogTimeData.getIsBundleTitle()) {
                        String bundleTitle2 = dilaogTimeData.getBundleTitle();
                        if (bundleTitle2 != null ? StringsKt.equals(bundleTitle2, bundleTitle, true) : false) {
                            dilaogTimeData.setSelectedTime(time != null ? time.getIsSelected() : false);
                        }
                    }
                }
            }
            if (times != null) {
                for (ButtonsRecyclerViewAdapter.DilaogTimeData dilaogTimeData2 : times) {
                    if (dilaogTimeData2.getIsBundleTitle() && !dilaogTimeData2.getIsSelectedTime()) {
                        return false;
                    }
                }
            }
            return times != null;
        }

        public static /* synthetic */ void showBundleCustomDialog$default(Companion companion, Context context, DialogEventListener dialogEventListener, List list, boolean z, boolean z2, int i, Object obj) {
            if ((i & 2) != 0) {
                dialogEventListener = null;
            }
            DialogEventListener dialogEventListener2 = dialogEventListener;
            if ((i & 8) != 0) {
                z = false;
            }
            boolean z3 = z;
            if ((i & 16) != 0) {
                z2 = true;
            }
            companion.showBundleCustomDialog(context, dialogEventListener2, list, z3, z2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void showBundleCustomDialog$lambda$3(DialogEventListener dialogEventListener, DialogInterface dialogInterface) {
            if (dialogEventListener != null) {
                dialogEventListener.dialogCancelListener(DialogCancelReason.CLICK_BLANK);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        @SensorsDataInstrumented
        public static final void showBundleCustomDialog$lambda$4(DialogEventListener dialogEventListener, Ref$ObjectRef ref$ObjectRef, ButtonsRecyclerViewAdapter buttonsRecyclerViewAdapter, AlertDialog alertDialog, View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (dialogEventListener != null) {
                dialogEventListener.dialogCancelListener(DialogCancelReason.CLICK_CONFIRM_BUTTON);
            }
            String selectedOfferId = buttonsRecyclerViewAdapter.getSelectedOfferId() != null ? buttonsRecyclerViewAdapter.getSelectedOfferId() : (String) ref$ObjectRef.element;
            ref$ObjectRef.element = selectedOfferId;
            if (dialogEventListener != null) {
                dialogEventListener.reviewAndPurchesesClickListener(selectedOfferId);
            }
            alertDialog.dismiss();
            SensorsDataAutoTrackHelper.trackViewOnClick(view);
            NBSActionInstrumentation.onClickEventExit();
        }

        /* JADX INFO: Access modifiers changed from: private */
        @SensorsDataInstrumented
        public static final void showBundleCustomDialog$lambda$5(DialogEventListener dialogEventListener, AlertDialog alertDialog, View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (dialogEventListener != null) {
                dialogEventListener.dialogCancelListener(DialogCancelReason.CLICK_CLOSE_BUTTON);
            }
            alertDialog.dismiss();
            SensorsDataAutoTrackHelper.trackViewOnClick(view);
            NBSActionInstrumentation.onClickEventExit();
        }

        /* JADX INFO: Access modifiers changed from: private */
        @SensorsDataInstrumented
        public static final void showBundleCustomDialog$lambda$6(ButtonsRecyclerViewAdapter buttonsRecyclerViewAdapter, AvenirTextView avenirTextView, DialogEventListener dialogEventListener, View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            buttonsRecyclerViewAdapter.resetTimes();
            avenirTextView.setEnabled(false);
            if (dialogEventListener != null) {
                dialogEventListener.clear();
            }
            SensorsDataAutoTrackHelper.trackViewOnClick(view);
            NBSActionInstrumentation.onClickEventExit();
        }

        public static /* synthetic */ void showCustomDialog$default(Companion companion, Context context, DialogEventListener dialogEventListener, List list, boolean z, boolean z2, int i, Object obj) {
            if ((i & 2) != 0) {
                dialogEventListener = null;
            }
            DialogEventListener dialogEventListener2 = dialogEventListener;
            if ((i & 8) != 0) {
                z = false;
            }
            boolean z3 = z;
            if ((i & 16) != 0) {
                z2 = true;
            }
            companion.showCustomDialog(context, dialogEventListener2, list, z3, z2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void showCustomDialog$lambda$0(DialogEventListener dialogEventListener, DialogInterface dialogInterface) {
            if (dialogEventListener != null) {
                dialogEventListener.dialogCancelListener(DialogCancelReason.CLICK_BLANK);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        @SensorsDataInstrumented
        public static final void showCustomDialog$lambda$1(DialogEventListener dialogEventListener, Ref$ObjectRef ref$ObjectRef, ButtonsRecyclerViewAdapter buttonsRecyclerViewAdapter, AlertDialog alertDialog, View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (dialogEventListener != null) {
                dialogEventListener.dialogCancelListener(DialogCancelReason.CLICK_CONFIRM_BUTTON);
            }
            String selectedOfferId = buttonsRecyclerViewAdapter.getSelectedOfferId() != null ? buttonsRecyclerViewAdapter.getSelectedOfferId() : (String) ref$ObjectRef.element;
            ref$ObjectRef.element = selectedOfferId;
            if (dialogEventListener != null) {
                dialogEventListener.reviewAndPurchesesClickListener(selectedOfferId);
            }
            alertDialog.dismiss();
            SensorsDataAutoTrackHelper.trackViewOnClick(view);
            NBSActionInstrumentation.onClickEventExit();
        }

        /* JADX INFO: Access modifiers changed from: private */
        @SensorsDataInstrumented
        public static final void showCustomDialog$lambda$2(DialogEventListener dialogEventListener, AlertDialog alertDialog, View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (dialogEventListener != null) {
                dialogEventListener.dialogCancelListener(DialogCancelReason.CLICK_CLOSE_BUTTON);
            }
            alertDialog.dismiss();
            SensorsDataAutoTrackHelper.trackViewOnClick(view);
            NBSActionInstrumentation.onClickEventExit();
        }

        /* JADX WARN: Code duplicated, block: B:35:0x009b  */
        /* JADX WARN: Code duplicated, block: B:41:0x00a7  */
        public final String selectOfferWhenNoOtherChoose(List<ButtonsRecyclerViewAdapter.DilaogTimeData> times, View view, boolean isSingle) {
            ArrayList arrayList;
            ArrayList arrayList2;
            int size;
            boolean z;
            List<String> timeMapbundleID;
            String str;
            Intrinsics.checkNotNullParameter(view, "view");
            String str2 = null;
            if (times != null) {
                arrayList = new ArrayList();
                for (Object obj : times) {
                    ButtonsRecyclerViewAdapter.DilaogTimeData dilaogTimeData = (ButtonsRecyclerViewAdapter.DilaogTimeData) obj;
                    if (dilaogTimeData.getItemType() == ButtonsRecyclerViewAdapter.CustomDilaogListItemType.CONTENT && dilaogTimeData.getIsEnable() && !dilaogTimeData.getIsInventoryNotEnough()) {
                        arrayList.add(obj);
                    }
                }
            } else {
                arrayList = null;
            }
            if (times != null) {
                arrayList2 = new ArrayList();
                for (Object obj2 : times) {
                    if (((ButtonsRecyclerViewAdapter.DilaogTimeData) obj2).getItemType() == ButtonsRecyclerViewAdapter.CustomDilaogListItemType.TITLE) {
                        arrayList2.add(obj2);
                    }
                }
            } else {
                arrayList2 = null;
            }
            int size2 = arrayList2 != null ? arrayList2.size() : 0;
            if (arrayList != null) {
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList3.add(((ButtonsRecyclerViewAdapter.DilaogTimeData) it.next()).getOfferID());
                }
                HashSet hashSet = CollectionsKt.toHashSet(arrayList3);
                if (hashSet != null) {
                    size = hashSet.size();
                } else {
                    size = 0;
                }
            } else {
                size = 0;
            }
            if (!isSingle) {
                if ((arrayList != null ? arrayList.size() : 0) != 0 && size2 != 0 && size2 == size) {
                    z = arrayList != null && size == arrayList.size();
                }
            } else if (arrayList == null || arrayList.size() != 1) {
            }
            if (z) {
                if (!isSingle) {
                    if (arrayList != null) {
                        Iterator it2 = arrayList.iterator();
                        loop6: while (true) {
                            timeMapbundleID = null;
                            while (true) {
                                if (!it2.hasNext()) {
                                    break loop6;
                                }
                                ButtonsRecyclerViewAdapter.DilaogTimeData dilaogTimeData2 = (ButtonsRecyclerViewAdapter.DilaogTimeData) it2.next();
                                dilaogTimeData2.setSelected(true);
                                if (dilaogTimeData2.getTimeMapbundleID() != null) {
                                    if (timeMapbundleID == null) {
                                        timeMapbundleID = dilaogTimeData2.getTimeMapbundleID();
                                    } else {
                                        List<String> timeMapbundleID2 = dilaogTimeData2.getTimeMapbundleID();
                                        Intrinsics.checkNotNull(timeMapbundleID2);
                                        Set setIntersect = CollectionsKt.intersect(timeMapbundleID, timeMapbundleID2);
                                        if (setIntersect != null) {
                                            timeMapbundleID = CollectionsKt.toMutableList((Collection) setIntersect);
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        timeMapbundleID = null;
                    }
                    if (timeMapbundleID != null) {
                        str2 = timeMapbundleID.get(0);
                    }
                } else if (arrayList != null) {
                    Iterator it3 = arrayList.iterator();
                    loop3: while (true) {
                        str = null;
                        while (true) {
                            if (!it3.hasNext()) {
                                break loop3;
                            }
                            ButtonsRecyclerViewAdapter.DilaogTimeData dilaogTimeData3 = (ButtonsRecyclerViewAdapter.DilaogTimeData) it3.next();
                            dilaogTimeData3.setSelected(true);
                            List<String> timeMapbundleID3 = dilaogTimeData3.getTimeMapbundleID();
                            if (timeMapbundleID3 != null) {
                                str = timeMapbundleID3.get(0);
                            }
                        }
                    }
                    str2 = str;
                }
                if (arrayList2 != null) {
                    Iterator it4 = arrayList2.iterator();
                    while (it4.hasNext()) {
                        ((ButtonsRecyclerViewAdapter.DilaogTimeData) it4.next()).setSelectedTime(true);
                    }
                }
            }
            ((AvenirTextView) view.findViewById(R.id.selectAvenirTextView)).setEnabled(z);
            return str2;
        }

        /* JADX WARN: Type inference failed for: r9v2, types: [android.app.Dialog, androidx.appcompat.app.AlertDialog, java.lang.Object] */
        public final void showBundleCustomDialog(Context context, final DialogEventListener dialogEventListener, final List<ButtonsRecyclerViewAdapter.DilaogTimeData> times, boolean isShowInventoryNotEnough, boolean isDefaultSelect) {
            Intrinsics.checkNotNullParameter(context, "context");
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.custom_dialog_view, (ViewGroup) null);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            View viewFindViewById = viewInflate.findViewById(R.id.clear);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            AvenirTextView avenirTextView = (AvenirTextView) viewFindViewById;
            avenirTextView.setVisibility(0);
            final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            ref$ObjectRef.element = isDefaultSelect ? selectOfferWhenNoOtherChoose(times, viewInflate, false) : null;
            View viewFindViewById2 = viewInflate.findViewById(R.id.timeListRecyclerView);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            CustomRecyclerView customRecyclerView = (CustomRecyclerView) viewFindViewById2;
            View viewFindViewById3 = viewInflate.findViewById(R.id.selectAvenirTextView);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            final AvenirTextView avenirTextView2 = (AvenirTextView) viewFindViewById3;
            View viewFindViewById4 = viewInflate.findViewById(R.id.inventoryNotEnoughAvenirTextView);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            final AvenirTextView avenirTextView3 = (AvenirTextView) viewFindViewById4;
            TimeButtonClickListener timeButtonClickListener = new TimeButtonClickListener() { // from class: com.disney.wdpro.support.dialog.CustomDialogUtils$Companion$showBundleCustomDialog$timeButtonClickListener$1
                @Override // com.disney.wdpro.support.dialog.CustomDialogUtils.TimeButtonClickListener
                public void timeButtonClickListener(ButtonsRecyclerViewAdapter.DilaogTimeData time) {
                    avenirTextView2.setEnabled(CustomDialogUtils.INSTANCE.isAllOfferTimeSelected(time, times));
                    boolean isSelected = time != null ? time.getIsSelected() : false;
                    if (isSelected) {
                        avenirTextView3.setVisibility(8);
                    }
                    CustomDialogUtils.DialogEventListener dialogEventListener2 = dialogEventListener;
                    if (dialogEventListener2 != null) {
                        dialogEventListener2.pickTimeSlot(isSelected);
                    }
                }
            };
            if (isShowInventoryNotEnough) {
                avenirTextView3.setVisibility(0);
            }
            final ButtonsRecyclerViewAdapter buttonsRecyclerViewAdapter = new ButtonsRecyclerViewAdapter(times, context, dialogEventListener, timeButtonClickListener);
            int recyclerViewWidth = getRecyclerViewWidth(context);
            buttonsRecyclerViewAdapter.setRecyclerviewWidth(recyclerViewWidth);
            customRecyclerView.setLayoutManager(new GridLayoutManager(context, recyclerViewWidth, 1, false));
            customRecyclerView.setAdapter(buttonsRecyclerViewAdapter);
            builder.setView(viewInflate);
            final ?? Show = builder.show();
            Intrinsics.checkNotNullExpressionValue(Show, "show(...)");
            Window window = Show.getWindow();
            if (window != null) {
                window.setGravity(80);
            }
            Window window2 = Show.getWindow();
            if (window2 != null) {
                window2.setWindowAnimations(R.style.dialogWindowAnim);
            }
            Window window3 = Show.getWindow();
            if (window3 != null) {
                window3.setBackgroundDrawableResource(R.drawable.custom_diaog_background);
            }
            Window window4 = Show.getWindow();
            WindowManager.LayoutParams attributes = window4 != null ? window4.getAttributes() : null;
            if (attributes != null) {
                attributes.width = -1;
            }
            if (attributes != null) {
                attributes.height = -2;
            }
            Window window5 = Show.getWindow();
            if (window5 != null) {
                window5.setAttributes(attributes);
            }
            Show.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.disney.wdpro.support.dialog.CustomDialogUtils$Companion$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    CustomDialogUtils.Companion.showBundleCustomDialog$lambda$3(dialogEventListener, dialogInterface);
                }
            });
            avenirTextView2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.dialog.CustomDialogUtils$Companion$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CustomDialogUtils.Companion.showBundleCustomDialog$lambda$4(dialogEventListener, ref$ObjectRef, buttonsRecyclerViewAdapter, Show, view);
                }
            });
            ((ImageView) viewInflate.findViewById(R.id.cancel)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.dialog.CustomDialogUtils$Companion$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CustomDialogUtils.Companion.showBundleCustomDialog$lambda$5(dialogEventListener, Show, view);
                }
            });
            avenirTextView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.dialog.CustomDialogUtils$Companion$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CustomDialogUtils.Companion.showBundleCustomDialog$lambda$6(buttonsRecyclerViewAdapter, avenirTextView2, dialogEventListener, view);
                }
            });
        }

        /* JADX WARN: Type inference failed for: r8v2, types: [android.app.Dialog, androidx.appcompat.app.AlertDialog, java.lang.Object] */
        public final void showCustomDialog(Context context, final DialogEventListener dialogEventListener, List<ButtonsRecyclerViewAdapter.DilaogTimeData> times, boolean isShowInventoryNotEnough, boolean isDefaultSelect) {
            Intrinsics.checkNotNullParameter(context, "context");
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.custom_dialog_view, (ViewGroup) null);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            ref$ObjectRef.element = isDefaultSelect ? selectOfferWhenNoOtherChoose(times, viewInflate, true) : null;
            View viewFindViewById = viewInflate.findViewById(R.id.timeListRecyclerView);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            CustomRecyclerView customRecyclerView = (CustomRecyclerView) viewFindViewById;
            View viewFindViewById2 = viewInflate.findViewById(R.id.selectAvenirTextView);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            final AvenirTextView avenirTextView = (AvenirTextView) viewFindViewById2;
            View viewFindViewById3 = viewInflate.findViewById(R.id.inventoryNotEnoughAvenirTextView);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            final AvenirTextView avenirTextView2 = (AvenirTextView) viewFindViewById3;
            TimeButtonClickListener timeButtonClickListener = new TimeButtonClickListener() { // from class: com.disney.wdpro.support.dialog.CustomDialogUtils$Companion$showCustomDialog$timeButtonClickListener$1
                @Override // com.disney.wdpro.support.dialog.CustomDialogUtils.TimeButtonClickListener
                public void timeButtonClickListener(ButtonsRecyclerViewAdapter.DilaogTimeData time) {
                    boolean isSelected = time != null ? time.getIsSelected() : false;
                    avenirTextView.setEnabled(isSelected);
                    if (isSelected) {
                        avenirTextView2.setVisibility(8);
                    }
                    CustomDialogUtils.DialogEventListener dialogEventListener2 = dialogEventListener;
                    if (dialogEventListener2 != null) {
                        dialogEventListener2.pickTimeSlot(isSelected);
                    }
                }
            };
            if (isShowInventoryNotEnough) {
                avenirTextView2.setVisibility(0);
            }
            final ButtonsRecyclerViewAdapter buttonsRecyclerViewAdapter = new ButtonsRecyclerViewAdapter(times, context, dialogEventListener, timeButtonClickListener);
            int recyclerViewWidth = getRecyclerViewWidth(context);
            buttonsRecyclerViewAdapter.setRecyclerviewWidth(recyclerViewWidth);
            customRecyclerView.setLayoutManager(new GridLayoutManager(context, recyclerViewWidth, 1, false));
            customRecyclerView.setAdapter(buttonsRecyclerViewAdapter);
            builder.setView(viewInflate);
            final ?? Show = builder.show();
            Intrinsics.checkNotNullExpressionValue(Show, "show(...)");
            Show.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.disney.wdpro.support.dialog.CustomDialogUtils$Companion$$ExternalSyntheticLambda4
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    CustomDialogUtils.Companion.showCustomDialog$lambda$0(dialogEventListener, dialogInterface);
                }
            });
            Window window = Show.getWindow();
            if (window != null) {
                window.setGravity(80);
            }
            Window window2 = Show.getWindow();
            if (window2 != null) {
                window2.setWindowAnimations(R.style.dialogWindowAnim);
            }
            Window window3 = Show.getWindow();
            if (window3 != null) {
                window3.setBackgroundDrawableResource(R.drawable.custom_diaog_background);
            }
            Window window4 = Show.getWindow();
            WindowManager.LayoutParams attributes = window4 != null ? window4.getAttributes() : null;
            if (attributes != null) {
                attributes.width = -1;
            }
            if (attributes != null) {
                attributes.height = -2;
            }
            Window window5 = Show.getWindow();
            if (window5 != null) {
                window5.setAttributes(attributes);
            }
            ((AvenirTextView) viewInflate.findViewById(R.id.selectAvenirTextView)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.dialog.CustomDialogUtils$Companion$$ExternalSyntheticLambda5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CustomDialogUtils.Companion.showCustomDialog$lambda$1(dialogEventListener, ref$ObjectRef, buttonsRecyclerViewAdapter, Show, view);
                }
            });
            ((ImageView) viewInflate.findViewById(R.id.cancel)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.dialog.CustomDialogUtils$Companion$$ExternalSyntheticLambda6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CustomDialogUtils.Companion.showCustomDialog$lambda$2(dialogEventListener, Show, view);
                }
            });
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\u0003H&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/support/dialog/CustomDialogUtils$DialogEventListener;", "", "reviewAndPurchesesClickListener", "", "id", "", "dialogCancelListener", "dialogCancelReason", "Lcom/disney/wdpro/support/dialog/DialogCancelReason;", "pickTimeSlot", "isPick", "", "clear", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface DialogEventListener {
        void clear();

        void dialogCancelListener(DialogCancelReason dialogCancelReason);

        void pickTimeSlot(boolean isPick);

        void reviewAndPurchesesClickListener(String id);
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/support/dialog/CustomDialogUtils$TimeButtonClickListener;", "", "timeButtonClickListener", "", "time", "Lcom/disney/wdpro/support/dialog/ButtonsRecyclerViewAdapter$DilaogTimeData;", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface TimeButtonClickListener {
        void timeButtonClickListener(ButtonsRecyclerViewAdapter.DilaogTimeData time);
    }
}
