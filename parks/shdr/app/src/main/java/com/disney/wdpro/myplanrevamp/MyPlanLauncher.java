package com.disney.wdpro.myplanrevamp;

import android.content.Context;
import android.content.Intent;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridActionConstants;
import com.disney.wdpro.myplanrevamp.constants.MyPlanConstants;
import com.disney.wdpro.myplanrevamp.model.MyPlanType;
import com.disney.wdpro.myplanrevamp.model.TicketAndPassEntryType;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class MyPlanLauncher {
    private final Context context;
    private boolean isShowFacialPassEntry;
    private MyPlanType myPlanType;
    private NavigationActivityType type;
    private String vid;

    /* JADX INFO: renamed from: com.disney.wdpro.myplanrevamp.MyPlanLauncher$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$myplanrevamp$MyPlanLauncher$NavigationActivityType;

        static {
            int[] iArr = new int[NavigationActivityType.values().length];
            $SwitchMap$com$disney$wdpro$myplanrevamp$MyPlanLauncher$NavigationActivityType = iArr;
            try {
                iArr[NavigationActivityType.MY_PLAN_DSP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$myplanrevamp$MyPlanLauncher$NavigationActivityType[NavigationActivityType.MY_PLAN_DPA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$myplanrevamp$MyPlanLauncher$NavigationActivityType[NavigationActivityType.MY_PLAN_AAP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$disney$wdpro$myplanrevamp$MyPlanLauncher$NavigationActivityType[NavigationActivityType.MY_PLAN_MAGIC_PASS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$disney$wdpro$myplanrevamp$MyPlanLauncher$NavigationActivityType[NavigationActivityType.MY_PLAN_EARLY_ENTRY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$disney$wdpro$myplanrevamp$MyPlanLauncher$NavigationActivityType[NavigationActivityType.MY_PLAN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$disney$wdpro$myplanrevamp$MyPlanLauncher$NavigationActivityType[NavigationActivityType.MY_PLAN_TICKET_AND_PASSES.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$disney$wdpro$myplanrevamp$MyPlanLauncher$NavigationActivityType[NavigationActivityType.MY_PLAN_TICKET_AND_PASSES_PASS_RENEW_ENTRY.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$disney$wdpro$myplanrevamp$MyPlanLauncher$NavigationActivityType[NavigationActivityType.MY_PLAN_TICKET_AND_PASSES_PASS_ACTIVE_ENTRY.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$disney$wdpro$myplanrevamp$MyPlanLauncher$NavigationActivityType[NavigationActivityType.MY_PLAN_TICKET_AND_PASSES_PASS_UPGRADE_ENTRY.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$disney$wdpro$myplanrevamp$MyPlanLauncher$NavigationActivityType[NavigationActivityType.MY_PLAN_TICKET_AND_PASSES_VID_ENTRY.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$disney$wdpro$myplanrevamp$MyPlanLauncher$NavigationActivityType[NavigationActivityType.MY_PLAN_HOTEL.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$disney$wdpro$myplanrevamp$MyPlanLauncher$NavigationActivityType[NavigationActivityType.MY_PLAN_COUPON.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    public enum NavigationActivityType {
        MY_PLAN,
        MY_PLAN_DSP,
        MY_PLAN_DPA,
        MY_PLAN_AAP,
        MY_PLAN_MAGIC_PASS,
        MY_PLAN_EARLY_ENTRY,
        MY_PLAN_TICKET_AND_PASSES,
        MY_PLAN_TICKET_AND_PASSES_PASS_RENEW_ENTRY,
        MY_PLAN_TICKET_AND_PASSES_PASS_ACTIVE_ENTRY,
        MY_PLAN_TICKET_AND_PASSES_PASS_UPGRADE_ENTRY,
        MY_PLAN_TICKET_AND_PASSES_VID_ENTRY,
        MY_PLAN_HOTEL,
        MY_PLAN_COUPON
    }

    public MyPlanLauncher(Context context, NavigationActivityType navigationActivityType) {
        this.myPlanType = MyPlanType.ALL;
        this.vid = "";
        this.context = context;
        this.type = navigationActivityType;
    }

    public MyPlanLauncher(Context context, NavigationActivityType navigationActivityType, String str) {
        this.myPlanType = MyPlanType.ALL;
        this.context = context;
        this.type = navigationActivityType;
        this.vid = str;
    }

    public MyPlanLauncher(Context context, NavigationActivityType navigationActivityType, boolean z) {
        this.myPlanType = MyPlanType.ALL;
        this.vid = "";
        this.context = context;
        this.type = navigationActivityType;
        this.isShowFacialPassEntry = z;
    }

    private Intent putExtraIntoIntent(Intent intent) {
        intent.putExtra(MyPlanConstants.Intent_LAND_PAGE_TYPE, MyPlanType.ALL);
        return intent;
    }

    private Intent putExtraIntoIntent(Intent intent, MyPlanType myPlanType) {
        intent.putExtra(MyPlanConstants.Intent_LAND_PAGE_TYPE, myPlanType);
        return intent;
    }

    private Intent putExtraIntoIntent(Intent intent, MyPlanType myPlanType, TicketAndPassEntryType ticketAndPassEntryType) {
        intent.putExtra(MyPlanConstants.Intent_LAND_PAGE_TYPE, myPlanType);
        intent.putExtra(MyPlanConstants.Intent_TICKET_PASS_ENTRY, ticketAndPassEntryType);
        return intent;
    }

    private Intent putExtraIntoIntent(Intent intent, MyPlanType myPlanType, TicketAndPassEntryType ticketAndPassEntryType, Boolean bool) {
        intent.putExtra(MyPlanConstants.Intent_LAND_PAGE_TYPE, myPlanType);
        intent.putExtra(MyPlanConstants.Intent_TICKET_PASS_ENTRY, ticketAndPassEntryType);
        intent.putExtra(MyPlanConstants.INTENT_KEY_TICKET_AND_PASS_IS_SHOW_FACIAL_PASS_ENTRY, bool);
        return intent;
    }

    private Intent putExtraIntoIntent(Intent intent, MyPlanType myPlanType, TicketAndPassEntryType ticketAndPassEntryType, String str) {
        intent.putExtra(MyPlanConstants.Intent_LAND_PAGE_TYPE, myPlanType);
        intent.putExtra(MyPlanConstants.Intent_TICKET_PASS_ENTRY, ticketAndPassEntryType);
        intent.putExtra(MyPlanConstants.INTENT_KEY_TICKET_AND_PASS_VID, str);
        return intent;
    }

    public Intent getIntent(Intent intent) {
        if (!NavigationActivityType.MY_PLAN.equals(this.type)) {
            SharedPreferenceUtility.putBoolean(this.context, HybridActionConstants.MYPLAN_REFRESH_WHEN_LOGIN, false);
        }
        switch (AnonymousClass1.$SwitchMap$com$disney$wdpro$myplanrevamp$MyPlanLauncher$NavigationActivityType[this.type.ordinal()]) {
            case 1:
                MyPlanType myPlanType = MyPlanType.DSP;
                this.myPlanType = myPlanType;
                return putExtraIntoIntent(intent, myPlanType);
            case 2:
                MyPlanType myPlanType2 = MyPlanType.DPA;
                this.myPlanType = myPlanType2;
                return putExtraIntoIntent(intent, myPlanType2);
            case 3:
                MyPlanType myPlanType3 = MyPlanType.AAP;
                this.myPlanType = myPlanType3;
                return putExtraIntoIntent(intent, myPlanType3);
            case 4:
                MyPlanType myPlanType4 = MyPlanType.MAGIC_PASS;
                this.myPlanType = myPlanType4;
                return putExtraIntoIntent(intent, myPlanType4);
            case 5:
                MyPlanType myPlanType5 = MyPlanType.Early_Entry;
                this.myPlanType = myPlanType5;
                return putExtraIntoIntent(intent, myPlanType5);
            case 6:
                MyPlanType myPlanType6 = MyPlanType.ALL;
                this.myPlanType = myPlanType6;
                return putExtraIntoIntent(intent, myPlanType6);
            case 7:
                MyPlanType myPlanType7 = MyPlanType.TICKET_AND_PASSES;
                this.myPlanType = myPlanType7;
                return putExtraIntoIntent(intent, myPlanType7);
            case 8:
                MyPlanType myPlanType8 = MyPlanType.TICKET_AND_PASSES;
                this.myPlanType = myPlanType8;
                return putExtraIntoIntent(intent, myPlanType8, TicketAndPassEntryType.PASS_RENEW_ENTRY);
            case 9:
                MyPlanType myPlanType9 = MyPlanType.TICKET_AND_PASSES;
                this.myPlanType = myPlanType9;
                return putExtraIntoIntent(intent, myPlanType9, TicketAndPassEntryType.PASS_ACTIVE_ENTRY, Boolean.valueOf(this.isShowFacialPassEntry));
            case 10:
                MyPlanType myPlanType10 = MyPlanType.TICKET_AND_PASSES;
                this.myPlanType = myPlanType10;
                return putExtraIntoIntent(intent, myPlanType10, TicketAndPassEntryType.PASS_UPGRADE_ENTRY);
            case 11:
                MyPlanType myPlanType11 = MyPlanType.TICKET_AND_PASSES;
                this.myPlanType = myPlanType11;
                return putExtraIntoIntent(intent, myPlanType11, TicketAndPassEntryType.CONFIRMID_OR_VID_ENTRY, this.vid);
            case 12:
                MyPlanType myPlanType12 = MyPlanType.HOTEL;
                this.myPlanType = myPlanType12;
                return putExtraIntoIntent(intent, myPlanType12);
            case 13:
                MyPlanType myPlanType13 = MyPlanType.COUPON;
                this.myPlanType = myPlanType13;
                return putExtraIntoIntent(intent, myPlanType13);
            default:
                return intent;
        }
    }
}
