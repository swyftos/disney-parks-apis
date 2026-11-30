package com.disney.wdpro.ticketsandpasses.di;

import com.disney.wdpro.passport.flutter.ui.PassportFlutterActivity;
import com.disney.wdpro.ticketsandpasses.flutter.ui.TicketsAndPassesFlutterActivity;
import com.disney.wdpro.ticketsandpasses.flutter.ui.TicketsAndPassesFlutterFragment;
import com.disney.wdpro.ticketsandpasses.ui.activities.TicketsAndPassesReassignActivity;
import com.disney.wdpro.ticketsandpasses.ui.activities.TicketsAndPassesStaticBlockoutCalendarActivity;
import com.disney.wdpro.ticketsandpasses.ui.activities.TicketsAndPassesViewActivity;
import com.disney.wdpro.ticketsandpasses.ui.fragments.TicketsAndPassesReassignEntitlementFragment;
import com.disney.wdpro.ticketsandpasses.ui.fragments.TicketsAndPassesStaticBlockoutCalendarFragment;
import com.disney.wdpro.ticketsandpasses.ui.fragments.TicketsAndPassesViewBaseFragment;
import com.disney.wdpro.ticketsandpasses.ui.fragments.TicketsAndPassesViewFragment;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public abstract class TicketsAndPassesBindingModule {
    abstract PassportFlutterActivity contributePassportFlutterActivity();

    abstract com.disney.wdpro.passport.flutter.ui.e contributePassportFlutterFragment();

    abstract TicketsAndPassesFlutterActivity contributeTicketsAndPassesFlutterActivity();

    abstract TicketsAndPassesFlutterFragment contributeTicketsAndPassesFlutterFragment();

    abstract TicketsAndPassesReassignActivity contributeTicketsAndPassesReassignActivity();

    abstract TicketsAndPassesReassignEntitlementFragment contributeTicketsAndPassesReassignEntitlementFragment();

    abstract TicketsAndPassesStaticBlockoutCalendarActivity contributeTicketsAndPassesStaticBlockoutCalendarActivity();

    abstract TicketsAndPassesStaticBlockoutCalendarFragment contributeTicketsAndPassesStaticBlockoutCalendarFragment();

    abstract TicketsAndPassesViewActivity contributeTicketsAndPassesViewActivity();

    abstract TicketsAndPassesViewBaseFragment contributeTicketsAndPassesViewBaseFragment();

    abstract TicketsAndPassesViewFragment contributeTicketsAndPassesViewFragment();
}
