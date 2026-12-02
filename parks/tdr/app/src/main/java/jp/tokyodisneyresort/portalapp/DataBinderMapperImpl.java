package jp.tokyodisneyresort.portalapp;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.d;
import androidx.databinding.e;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.ArrayList;
import java.util.List;
import p073x7.A0;
import p073x7.A1;
import p073x7.A2;
import p073x7.A3;
import p073x7.A4;
import p073x7.A5;
import p073x7.A6;
import p073x7.A7;
import p073x7.B;
import p073x7.C0;
import p073x7.C1;
import p073x7.C1954a0;
import p073x7.C1955a1;
import p073x7.C1956a2;
import p073x7.C1957a3;
import p073x7.C1958a4;
import p073x7.C1959a5;
import p073x7.C1960a6;
import p073x7.C1961a7;
import p073x7.C1962b;
import p073x7.C1972c0;
import p073x7.C1973c1;
import p073x7.C1974c2;
import p073x7.C1975c3;
import p073x7.C1976c4;
import p073x7.C1977c5;
import p073x7.C1978c6;
import p073x7.C1979c7;
import p073x7.C1980d;
import p073x7.C1990e0;
import p073x7.C1991e1;
import p073x7.C1992e2;
import p073x7.C1993e3;
import p073x7.C1994e4;
import p073x7.C1995e5;
import p073x7.C1996e6;
import p073x7.C1997e7;
import p073x7.C1998f;
import p073x7.C2;
import p073x7.C2008g0;
import p073x7.C2009g1;
import p073x7.C2010g2;
import p073x7.C2011g3;
import p073x7.C2012g4;
import p073x7.C2013g5;
import p073x7.C2014g6;
import p073x7.C2015g7;
import p073x7.C2016h;
import p073x7.C2026i0;
import p073x7.C2027i1;
import p073x7.C2028i2;
import p073x7.C2029i3;
import p073x7.C2030i4;
import p073x7.C2031i5;
import p073x7.C2032i6;
import p073x7.C2033i7;
import p073x7.C2034j;
import p073x7.C2044k0;
import p073x7.C2045k1;
import p073x7.C2046k2;
import p073x7.C2047k3;
import p073x7.C2048k4;
import p073x7.C2049k5;
import p073x7.C2050k6;
import p073x7.C2051k7;
import p073x7.C2052l;
import p073x7.C2062m0;
import p073x7.C2063m1;
import p073x7.C2064m2;
import p073x7.C2065m3;
import p073x7.C2066m4;
import p073x7.C2067m5;
import p073x7.C2068m6;
import p073x7.C2069m7;
import p073x7.C2070n;
import p073x7.C2080o0;
import p073x7.C2081o1;
import p073x7.C2082o2;
import p073x7.C2083o3;
import p073x7.C2084o4;
import p073x7.C2085o5;
import p073x7.C2086o6;
import p073x7.C2087o7;
import p073x7.C2088p;
import p073x7.C2098q0;
import p073x7.C2099q1;
import p073x7.C2100q2;
import p073x7.C2101q3;
import p073x7.C2102q4;
import p073x7.C2103q5;
import p073x7.C2104q6;
import p073x7.C2105q7;
import p073x7.C2115s0;
import p073x7.C2116s1;
import p073x7.C2117s2;
import p073x7.C2118s3;
import p073x7.C2119s4;
import p073x7.C2120s5;
import p073x7.C2121s6;
import p073x7.C2122s7;
import p073x7.C2123t;
import p073x7.C2133u0;
import p073x7.C2134u1;
import p073x7.C2135u2;
import p073x7.C2136u3;
import p073x7.C2137u4;
import p073x7.C2138u5;
import p073x7.C2139u6;
import p073x7.C2140u7;
import p073x7.C2141v;
import p073x7.C2151w0;
import p073x7.C2152w1;
import p073x7.C2153w2;
import p073x7.C2154w3;
import p073x7.C2155w4;
import p073x7.C2156w5;
import p073x7.C2157w6;
import p073x7.C2158w7;
import p073x7.C2159x;
import p073x7.C2169y0;
import p073x7.C2170y1;
import p073x7.C2172y3;
import p073x7.C2173y4;
import p073x7.C2174y5;
import p073x7.C2175y6;
import p073x7.C2176y7;
import p073x7.C2177z;
import p073x7.C3;
import p073x7.C4;
import p073x7.C5;
import p073x7.C6;
import p073x7.C7;
import p073x7.D;
import p073x7.E0;
import p073x7.E1;
import p073x7.E2;
import p073x7.E3;
import p073x7.E4;
import p073x7.E5;
import p073x7.E6;
import p073x7.E7;
import p073x7.F;
import p073x7.G0;
import p073x7.G1;
import p073x7.G2;
import p073x7.G3;
import p073x7.G4;
import p073x7.G5;
import p073x7.G6;
import p073x7.G7;
import p073x7.H;
import p073x7.I0;
import p073x7.I1;
import p073x7.I2;
import p073x7.I3;
import p073x7.I4;
import p073x7.I5;
import p073x7.I7;
import p073x7.J;
import p073x7.K0;
import p073x7.K1;
import p073x7.K2;
import p073x7.K3;
import p073x7.K4;
import p073x7.K5;
import p073x7.K6;
import p073x7.K7;
import p073x7.L;
import p073x7.M0;
import p073x7.M1;
import p073x7.M2;
import p073x7.M3;
import p073x7.M4;
import p073x7.M5;
import p073x7.M6;
import p073x7.M7;
import p073x7.N;
import p073x7.O0;
import p073x7.O1;
import p073x7.O2;
import p073x7.O3;
import p073x7.O4;
import p073x7.O5;
import p073x7.O6;
import p073x7.O7;
import p073x7.P;
import p073x7.Q0;
import p073x7.Q1;
import p073x7.Q2;
import p073x7.Q3;
import p073x7.Q4;
import p073x7.Q5;
import p073x7.Q6;
import p073x7.Q7;
import p073x7.S;
import p073x7.S0;
import p073x7.S1;
import p073x7.S2;
import p073x7.S3;
import p073x7.S4;
import p073x7.S5;
import p073x7.S6;
import p073x7.S7;
import p073x7.U;
import p073x7.U0;
import p073x7.U1;
import p073x7.U2;
import p073x7.U3;
import p073x7.U4;
import p073x7.U5;
import p073x7.U6;
import p073x7.U7;
import p073x7.W;
import p073x7.W0;
import p073x7.W1;
import p073x7.W2;
import p073x7.W3;
import p073x7.W4;
import p073x7.W5;
import p073x7.W6;
import p073x7.W7;
import p073x7.Y;
import p073x7.Y0;
import p073x7.Y1;
import p073x7.Y2;
import p073x7.Y3;
import p073x7.Y4;
import p073x7.Y5;
import p073x7.Y6;
import p073x7.Z7;
import p073x7.r;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class DataBinderMapperImpl extends d {
    private static final SparseIntArray a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(231);
        a = sparseIntArray;
        sparseIntArray.put(R$layout.activity_avatar_select, 1);
        sparseIntArray.put(R$layout.activity_braze_content_cards, 2);
        sparseIntArray.put(R$layout.activity_braze_web_view, 3);
        sparseIntArray.put(R$layout.activity_content_conflict, 4);
        sparseIntArray.put(R$layout.activity_creditcard_info, 5);
        sparseIntArray.put(R$layout.activity_debug_setting, 6);
        sparseIntArray.put(R$layout.activity_detail_map, 7);
        sparseIntArray.put(R$layout.activity_entry_request, 8);
        sparseIntArray.put(R$layout.activity_entry_request_info, 9);
        sparseIntArray.put(R$layout.activity_fast_pass_info, 10);
        sparseIntArray.put(R$layout.activity_fastpass_cancel, 11);
        sparseIntArray.put(R$layout.activity_fastpass_detail, 12);
        sparseIntArray.put(R$layout.activity_fastpass_nonstandard_detail, 13);
        sparseIntArray.put(R$layout.activity_filter, 14);
        sparseIntArray.put(R$layout.activity_funderful_qr_scan, 15);
        sparseIntArray.put(R$layout.activity_future_multi_assign, 16);
        sparseIntArray.put(R$layout.activity_goods_barcode_scan, 17);
        sparseIntArray.put(R$layout.activity_join_group_id, 18);
        sparseIntArray.put(R$layout.activity_login, 19);
        sparseIntArray.put(R$layout.activity_main, 20);
        sparseIntArray.put(R$layout.activity_message_detail, 21);
        sparseIntArray.put(R$layout.activity_message_list, 22);
        sparseIntArray.put(R$layout.activity_mobile_order_ticket_select, 23);
        sparseIntArray.put(R$layout.activity_mobile_order_web_view, 24);
        sparseIntArray.put(R$layout.activity_news_detail, 25);
        sparseIntArray.put(R$layout.activity_news_list, 26);
        sparseIntArray.put(R$layout.activity_nickname_change, 27);
        sparseIntArray.put(R$layout.activity_notification_settings, 28);
        sparseIntArray.put(R$layout.activity_other_information, 29);
        sparseIntArray.put(R$layout.activity_park_information, 30);
        sparseIntArray.put(R$layout.activity_photo_key, 31);
        sparseIntArray.put(R$layout.activity_photo_map, 32);
        sparseIntArray.put(R$layout.activity_photo_tutorial, 33);
        sparseIntArray.put(R$layout.activity_premier_access, 34);
        sparseIntArray.put(R$layout.activity_priority_pass, 35);
        sparseIntArray.put(R$layout.activity_purchase_history, 36);
        sparseIntArray.put(R$layout.activity_recommend_foods_detail, 37);
        sparseIntArray.put(R$layout.activity_refactored_fastpass, 38);
        sparseIntArray.put(R$layout.activity_spotlight_detail, 39);
        sparseIntArray.put(R$layout.activity_ticket_detail, 40);
        sparseIntArray.put(R$layout.activity_tps_ticket_select, 41);
        sparseIntArray.put(R$layout.activity_tps_web_view, 42);
        sparseIntArray.put(R$layout.activity_tvc2_web_view, 43);
        sparseIntArray.put(R$layout.activity_use_date_select, 44);
        sparseIntArray.put(R$layout.activity_user_agreement_and_commercial_items, 45);
        sparseIntArray.put(R$layout.activity_user_settings, 46);
        sparseIntArray.put(R$layout.activity_web_view, 47);
        sparseIntArray.put(R$layout.activity_winning_entry_request_detail, 48);
        sparseIntArray.put(R$layout.bottom_sheet_category_select, 49);
        sparseIntArray.put(R$layout.bottom_sheet_date_select, 50);
        sparseIntArray.put(R$layout.bottom_sheet_route_select, 51);
        sparseIntArray.put(R$layout.bottom_sheet_route_step_detail, 52);
        sparseIntArray.put(R$layout.custom_all_night_day_time, 53);
        sparseIntArray.put(R$layout.custom_appear_animation_view, 54);
        sparseIntArray.put(R$layout.custom_attraction_detail, 55);
        sparseIntArray.put(R$layout.custom_calendar_list, 56);
        sparseIntArray.put(R$layout.custom_clear_edit_text, 57);
        sparseIntArray.put(R$layout.custom_content_facility_view, 58);
        sparseIntArray.put(R$layout.custom_credit_info_input_screen, 59);
        sparseIntArray.put(R$layout.custom_date_select_list, 60);
        sparseIntArray.put(R$layout.custom_entertainment_detail, 61);
        sparseIntArray.put(R$layout.custom_entry_request_select, 62);
        sparseIntArray.put(R$layout.custom_entry_request_ticket_info, 63);
        sparseIntArray.put(R$layout.custom_entry_request_time, 64);
        sparseIntArray.put(R$layout.custom_experience_share_member_list, 65);
        sparseIntArray.put(R$layout.custom_facility_detail_top, 66);
        sparseIntArray.put(R$layout.custom_facility_explanation_item, 67);
        sparseIntArray.put(R$layout.custom_facility_suspensions, 68);
        sparseIntArray.put(R$layout.custom_facility_suspentions_detail, 69);
        sparseIntArray.put(R$layout.custom_fast_pass_info, 70);
        sparseIntArray.put(R$layout.custom_fastpass_available, 71);
        sparseIntArray.put(R$layout.custom_fastpass_ticket_view, 72);
        sparseIntArray.put(R$layout.custom_greeting_detail, 73);
        sparseIntArray.put(R$layout.custom_key_assign_icon, 74);
        sparseIntArray.put(R$layout.custom_list_mode_layout, 75);
        sparseIntArray.put(R$layout.custom_olc_web_view_error, 76);
        sparseIntArray.put(R$layout.custom_online_check_in_card, 77);
        sparseIntArray.put(R$layout.custom_online_check_in_explanation_view, 78);
        sparseIntArray.put(R$layout.custom_online_check_in_group_toolbar, 79);
        sparseIntArray.put(R$layout.custom_online_check_in_guide, 80);
        sparseIntArray.put(R$layout.custom_online_check_in_guide_tab, 81);
        sparseIntArray.put(R$layout.custom_online_check_in_image_room_number, 82);
        sparseIntArray.put(R$layout.custom_online_check_in_information_list, 83);
        sparseIntArray.put(R$layout.custom_operating_hours, 84);
        sparseIntArray.put(R$layout.custom_order_content_confirmation_cd, 85);
        sparseIntArray.put(R$layout.custom_order_content_confirmation_download, 86);
        sparseIntArray.put(R$layout.custom_payment_options, 87);
        sparseIntArray.put(R$layout.custom_photo_detail, 88);
        sparseIntArray.put(R$layout.custom_premier_access_confirm_use_time_and_ticket_view, 89);
        sparseIntArray.put(R$layout.custom_recommend_foods_card, 90);
        sparseIntArray.put(R$layout.custom_recommend_foods_card_list, 91);
        sparseIntArray.put(R$layout.custom_recommend_goods_card, 92);
        sparseIntArray.put(R$layout.custom_recommend_goods_card_list, 93);
        sparseIntArray.put(R$layout.custom_reservation_bbq_detail, 94);
        sparseIntArray.put(R$layout.custom_reservation_explanation_item, 95);
        sparseIntArray.put(R$layout.custom_reservation_greeting_detail, 96);
        sparseIntArray.put(R$layout.custom_reservation_hotel_detail, 97);
        sparseIntArray.put(R$layout.custom_reservation_nehops_hotel_detail, 98);
        sparseIntArray.put(R$layout.custom_reservation_programs_detail, 99);
        sparseIntArray.put(R$layout.custom_reservation_restaurant_detail, 100);
        sparseIntArray.put(R$layout.custom_reservation_show_detail, 101);
        sparseIntArray.put(R$layout.custom_reservation_show_restaurant_detail, 102);
        sparseIntArray.put(R$layout.custom_restaurant_detail, 103);
        sparseIntArray.put(R$layout.custom_select_area, 104);
        sparseIntArray.put(R$layout.custom_select_duration_time, 105);
        sparseIntArray.put(R$layout.custom_service_detail, 106);
        sparseIntArray.put(R$layout.custom_shop_detail, 107);
        sparseIntArray.put(R$layout.custom_show_place_seat_explanation_item, 108);
        sparseIntArray.put(R$layout.custom_show_seat_explanation_item, 109);
        sparseIntArray.put(R$layout.custom_smart_check_in_video, 110);
        sparseIntArray.put(R$layout.custom_snapphoto_detail, 111);
        sparseIntArray.put(R$layout.custom_spotlight_item, 112);
        sparseIntArray.put(R$layout.custom_standby_pass_time_select_item, 113);
        sparseIntArray.put(R$layout.custom_ticket_detail, 114);
        sparseIntArray.put(R$layout.custom_ticket_detail_back, 115);
        sparseIntArray.put(R$layout.custom_ticket_detail_list, 116);
        sparseIntArray.put(R$layout.custom_ticket_detail_notice, 117);
        sparseIntArray.put(R$layout.custom_ticket_pager, 118);
        sparseIntArray.put(R$layout.custom_time_layout, 119);
        sparseIntArray.put(R$layout.custom_time_select_caution, 120);
        sparseIntArray.put(R$layout.custom_time_select_header, 121);
        sparseIntArray.put(R$layout.custom_tutorial, 122);
        sparseIntArray.put(R$layout.custom_use_ticket_view, 123);
        sparseIntArray.put(R$layout.custom_user_id_edit_layout, 124);
        sparseIntArray.put(R$layout.custom_user_password_edit_layout, 125);
        sparseIntArray.put(R$layout.dialog_before_login, 126);
        sparseIntArray.put(R$layout.dialog_content_selection_confirm, 127);
        sparseIntArray.put(R$layout.dialog_loading_blur, 128);
        sparseIntArray.put(R$layout.dialog_olc_realtime_blur, 129);
        sparseIntArray.put(R$layout.dialog_olc_scrollable_blur, 130);
        sparseIntArray.put(R$layout.dialog_photo_delivery_destination, 131);
        sparseIntArray.put(R$layout.dialog_photo_download, 132);
        sparseIntArray.put(R$layout.dialog_ride_shot_auto_link_confirmation, 133);
        sparseIntArray.put(R$layout.dialog_ride_shot_auto_photo_confirm, 134);
        sparseIntArray.put(R$layout.dialog_ride_shot_photo_confirm, 135);
        sparseIntArray.put(R$layout.dialog_seat_select, 136);
        sparseIntArray.put(R$layout.dialog_sort_type_select, 137);
        sparseIntArray.put(R$layout.dialog_take_over, 138);
        sparseIntArray.put(R$layout.dialog_take_over_palpalooza, 139);
        sparseIntArray.put(R$layout.fragment_assign, 140);
        sparseIntArray.put(R$layout.fragment_attention, 141);
        sparseIntArray.put(R$layout.fragment_attraction_detail, 142);
        sparseIntArray.put(R$layout.fragment_authorize_web_view, 143);
        sparseIntArray.put(R$layout.fragment_barcode_scan, 144);
        sparseIntArray.put(R$layout.fragment_check_in, 145);
        sparseIntArray.put(R$layout.fragment_content_conflict, 146);
        sparseIntArray.put(R$layout.fragment_content_time_select, 147);
        sparseIntArray.put(R$layout.fragment_convenience_store_prepaid, 148);
        sparseIntArray.put(R$layout.fragment_delivery_time, 149);
        sparseIntArray.put(R$layout.fragment_entertainment_detail, 150);
        sparseIntArray.put(R$layout.fragment_entry_request_confirm, 151);
        sparseIntArray.put(R$layout.fragment_entry_request_conflict, 152);
        sparseIntArray.put(R$layout.fragment_entry_request_detail, 153);
        sparseIntArray.put(R$layout.fragment_entry_request_pre_confirm, 154);
        sparseIntArray.put(R$layout.fragment_entry_request_select, 155);
        sparseIntArray.put(R$layout.fragment_entry_request_ticket_confirm, 156);
        sparseIntArray.put(R$layout.fragment_entry_request_ticket_select, 157);
        sparseIntArray.put(R$layout.fragment_entry_request_time_select, 158);
        sparseIntArray.put(R$layout.fragment_experience_share_group_member_list, 159);
        sparseIntArray.put(R$layout.fragment_experience_share_room_key_user_list, 160);
        sparseIntArray.put(R$layout.fragment_experience_share_room_key_user_select, 161);
        sparseIntArray.put(R$layout.fragment_facility_detail, 162);
        sparseIntArray.put(R$layout.fragment_facility_select, 163);
        sparseIntArray.put(R$layout.fragment_fastpass_confirm, 164);
        sparseIntArray.put(R$layout.fragment_greeting_detail, 165);
        sparseIntArray.put(R$layout.fragment_how_to_use_online_check_in, 166);
        sparseIntArray.put(R$layout.fragment_main_map, 167);
        sparseIntArray.put(R$layout.fragment_minimum_attend, 168);
        sparseIntArray.put(R$layout.fragment_online_check_in_guide, 169);
        sparseIntArray.put(R$layout.fragment_online_check_in_information, 170);
        sparseIntArray.put(R$layout.fragment_online_check_in_notice, 171);
        sparseIntArray.put(R$layout.fragment_online_photo_cd_label, 172);
        sparseIntArray.put(R$layout.fragment_order_complete, 173);
        sparseIntArray.put(R$layout.fragment_order_confirmation, 174);
        sparseIntArray.put(R$layout.fragment_order_detail, 175);
        sparseIntArray.put(R$layout.fragment_order_fixing, 176);
        sparseIntArray.put(R$layout.fragment_payment_delivery_target, 177);
        sparseIntArray.put(R$layout.fragment_payment_methods_change, 178);
        sparseIntArray.put(R$layout.fragment_photo_list, 179);
        sparseIntArray.put(R$layout.fragment_photo_map, 180);
        sparseIntArray.put(R$layout.fragment_photo_map_list, 181);
        sparseIntArray.put(R$layout.fragment_photo_purchase_history_list, 182);
        sparseIntArray.put(R$layout.fragment_premier_access_confirm_screen, 183);
        sparseIntArray.put(R$layout.fragment_premier_access_purchase_agreement, 184);
        sparseIntArray.put(R$layout.fragment_premier_access_select_area, 185);
        sparseIntArray.put(R$layout.fragment_premier_access_select_child_seat, 186);
        sparseIntArray.put(R$layout.fragment_premier_access_select_duration, 187);
        sparseIntArray.put(R$layout.fragment_premier_access_ticket_confirm, 188);
        sparseIntArray.put(R$layout.fragment_priority_pass_confirm_screen, 189);
        sparseIntArray.put(R$layout.fragment_ride_shot_scan, 190);
        sparseIntArray.put(R$layout.fragment_smart_key, 191);
        sparseIntArray.put(R$layout.fragment_standby_pass_ticket_confirm, 192);
        sparseIntArray.put(R$layout.fragment_ticket_select, 193);
        sparseIntArray.put(R$layout.fragment_unlock_tutorial, 194);
        sparseIntArray.put(R$layout.layout_content_conflict, 195);
        sparseIntArray.put(R$layout.layout_facilty_suspensions, 196);
        sparseIntArray.put(R$layout.layout_guide_time, 197);
        sparseIntArray.put(R$layout.list_item_attraction, 198);
        sparseIntArray.put(R$layout.list_item_avatar, 199);
        sparseIntArray.put(R$layout.list_item_bottom_sheet_category_select_view, 200);
        sparseIntArray.put(R$layout.list_item_card_attraction, 201);
        sparseIntArray.put(R$layout.list_item_card_greeting, 202);
        sparseIntArray.put(R$layout.list_item_card_snapphoto, 203);
        sparseIntArray.put(R$layout.list_item_data_utilization, 204);
        sparseIntArray.put(R$layout.list_item_date_select_bottom_sheet, 205);
        sparseIntArray.put(R$layout.list_item_experience_share, 206);
        sparseIntArray.put(R$layout.list_item_experience_share_group_member, 207);
        sparseIntArray.put(R$layout.list_item_experience_share_member, 208);
        sparseIntArray.put(R$layout.list_item_experience_share_room_key_select, 209);
        sparseIntArray.put(R$layout.list_item_experience_share_room_key_select_section_header, 210);
        sparseIntArray.put(R$layout.list_item_experience_share_room_key_user, 211);
        sparseIntArray.put(R$layout.list_item_experience_share_room_key_user_header, 212);
        sparseIntArray.put(R$layout.list_item_future_multi_assignable_member, 213);
        sparseIntArray.put(R$layout.list_item_future_multi_assignable_member_header, 214);
        sparseIntArray.put(R$layout.list_item_greeting, 215);
        sparseIntArray.put(R$layout.list_item_minimum_attend_route_list_sub_header, 216);
        sparseIntArray.put(R$layout.list_item_my_data_utilization, 217);
        sparseIntArray.put(R$layout.list_item_my_online_photo, 218);
        sparseIntArray.put(R$layout.list_item_online_check_in_information_guide, 219);
        sparseIntArray.put(R$layout.list_item_online_check_in_information_notice, 220);
        sparseIntArray.put(R$layout.list_item_online_check_in_room_info, 221);
        sparseIntArray.put(R$layout.list_item_online_check_in_route, 222);
        sparseIntArray.put(R$layout.list_item_online_check_in_route_empty, 223);
        sparseIntArray.put(R$layout.list_item_photo_list_card, 224);
        sparseIntArray.put(R$layout.list_item_photo_list_header, 225);
        sparseIntArray.put(R$layout.list_item_photo_list_large, 226);
        sparseIntArray.put(R$layout.list_item_photo_list_sub_header, 227);
        sparseIntArray.put(R$layout.list_item_route_select, 228);
        sparseIntArray.put(R$layout.list_item_snapphoto, 229);
        sparseIntArray.put(R$layout.list_item_standby_pass_time_select_item_time_range, 230);
        sparseIntArray.put(R$layout.view_photo_card, 231);
    }

    private final ViewDataBinding d(e eVar, View view, int i, Object obj) {
        switch (i) {
            case 1:
                if ("layout/activity_avatar_select_0".equals(obj)) {
                    return new C1962b(eVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_avatar_select is invalid. Received: " + obj);
            case 2:
                if ("layout/activity_braze_content_cards_0".equals(obj)) {
                    return new C1980d(eVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_braze_content_cards is invalid. Received: " + obj);
            case 3:
                if ("layout/activity_braze_web_view_0".equals(obj)) {
                    return new C1998f(eVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_braze_web_view is invalid. Received: " + obj);
            case 4:
                if ("layout/activity_content_conflict_0".equals(obj)) {
                    return new C2016h(eVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_content_conflict is invalid. Received: " + obj);
            case 5:
                if ("layout/activity_creditcard_info_0".equals(obj)) {
                    return new C2034j(eVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_creditcard_info is invalid. Received: " + obj);
            case 6:
                if ("layout/activity_debug_setting_0".equals(obj)) {
                    return new C2052l(eVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_debug_setting is invalid. Received: " + obj);
            case 7:
                if ("layout/activity_detail_map_0".equals(obj)) {
                    return new C2070n(eVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_detail_map is invalid. Received: " + obj);
            case 8:
                if ("layout/activity_entry_request_0".equals(obj)) {
                    return new C2088p(eVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_entry_request is invalid. Received: " + obj);
            case 9:
                if ("layout/activity_entry_request_info_0".equals(obj)) {
                    return new r(eVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_entry_request_info is invalid. Received: " + obj);
            case 10:
                if ("layout/activity_fast_pass_info_0".equals(obj)) {
                    return new C2123t(eVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_fast_pass_info is invalid. Received: " + obj);
            case 11:
                if ("layout/activity_fastpass_cancel_0".equals(obj)) {
                    return new C2141v(eVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_fastpass_cancel is invalid. Received: " + obj);
            case 12:
                if ("layout/activity_fastpass_detail_0".equals(obj)) {
                    return new C2159x(eVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_fastpass_detail is invalid. Received: " + obj);
            case 13:
                if ("layout/activity_fastpass_nonstandard_detail_0".equals(obj)) {
                    return new C2177z(eVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_fastpass_nonstandard_detail is invalid. Received: " + obj);
            case 14:
                if ("layout/activity_filter_0".equals(obj)) {
                    return new B(eVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_filter is invalid. Received: " + obj);
            case 15:
                if ("layout/activity_funderful_qr_scan_0".equals(obj)) {
                    return new D(eVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_funderful_qr_scan is invalid. Received: " + obj);
            case 16:
                if ("layout/activity_future_multi_assign_0".equals(obj)) {
                    return new F(eVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_future_multi_assign is invalid. Received: " + obj);
            case 17:
                if ("layout/activity_goods_barcode_scan_0".equals(obj)) {
                    return new H(eVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_goods_barcode_scan is invalid. Received: " + obj);
            case 18:
                if ("layout/activity_join_group_id_0".equals(obj)) {
                    return new J(eVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_join_group_id is invalid. Received: " + obj);
            case 19:
                if ("layout/activity_login_0".equals(obj)) {
                    return new L(eVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_login is invalid. Received: " + obj);
            case 20:
                if ("layout/activity_main_0".equals(obj)) {
                    return new N(eVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_main is invalid. Received: " + obj);
            case 21:
                if ("layout/activity_message_detail_0".equals(obj)) {
                    return new P(eVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_message_detail is invalid. Received: " + obj);
            case 22:
                if ("layout/activity_message_list_0".equals(obj)) {
                    return new S(eVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_message_list is invalid. Received: " + obj);
            case 23:
                if ("layout/activity_mobile_order_ticket_select_0".equals(obj)) {
                    return new U(eVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_mobile_order_ticket_select is invalid. Received: " + obj);
            case 24:
                if ("layout/activity_mobile_order_web_view_0".equals(obj)) {
                    return new W(eVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_mobile_order_web_view is invalid. Received: " + obj);
            case 25:
                if ("layout/activity_news_detail_0".equals(obj)) {
                    return new Y(eVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_news_detail is invalid. Received: " + obj);
            case 26:
                if ("layout/activity_news_list_0".equals(obj)) {
                    return new C1954a0(eVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_news_list is invalid. Received: " + obj);
            case 27:
                if ("layout/activity_nickname_change_0".equals(obj)) {
                    return new C1972c0(eVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_nickname_change is invalid. Received: " + obj);
            case 28:
                if ("layout/activity_notification_settings_0".equals(obj)) {
                    return new C1990e0(eVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_notification_settings is invalid. Received: " + obj);
            case 29:
                if ("layout/activity_other_information_0".equals(obj)) {
                    return new C2008g0(eVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_other_information is invalid. Received: " + obj);
            case 30:
                if ("layout/activity_park_information_0".equals(obj)) {
                    return new C2026i0(eVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_park_information is invalid. Received: " + obj);
            case 31:
                if ("layout/activity_photo_key_0".equals(obj)) {
                    return new C2044k0(eVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_photo_key is invalid. Received: " + obj);
            case 32:
                if ("layout/activity_photo_map_0".equals(obj)) {
                    return new C2062m0(eVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_photo_map is invalid. Received: " + obj);
            case 33:
                if ("layout/activity_photo_tutorial_0".equals(obj)) {
                    return new C2080o0(eVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_photo_tutorial is invalid. Received: " + obj);
            case 34:
                if ("layout/activity_premier_access_0".equals(obj)) {
                    return new C2098q0(eVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_premier_access is invalid. Received: " + obj);
            case 35:
                if ("layout/activity_priority_pass_0".equals(obj)) {
                    return new C2115s0(eVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_priority_pass is invalid. Received: " + obj);
            case 36:
                if ("layout/activity_purchase_history_0".equals(obj)) {
                    return new C2133u0(eVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_purchase_history is invalid. Received: " + obj);
            case 37:
                if ("layout/activity_recommend_foods_detail_0".equals(obj)) {
                    return new C2151w0(eVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_recommend_foods_detail is invalid. Received: " + obj);
            case 38:
                if ("layout/activity_refactored_fastpass_0".equals(obj)) {
                    return new C2169y0(eVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_refactored_fastpass is invalid. Received: " + obj);
            case 39:
                if ("layout/activity_spotlight_detail_0".equals(obj)) {
                    return new A0(eVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_spotlight_detail is invalid. Received: " + obj);
            case 40:
                if ("layout/activity_ticket_detail_0".equals(obj)) {
                    return new C0(eVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_ticket_detail is invalid. Received: " + obj);
            case 41:
                if ("layout/activity_tps_ticket_select_0".equals(obj)) {
                    return new E0(eVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_tps_ticket_select is invalid. Received: " + obj);
            case 42:
                if ("layout/activity_tps_web_view_0".equals(obj)) {
                    return new G0(eVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_tps_web_view is invalid. Received: " + obj);
            case 43:
                if ("layout/activity_tvc2_web_view_0".equals(obj)) {
                    return new I0(eVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_tvc2_web_view is invalid. Received: " + obj);
            case 44:
                if ("layout/activity_use_date_select_0".equals(obj)) {
                    return new K0(eVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_use_date_select is invalid. Received: " + obj);
            case 45:
                if ("layout/activity_user_agreement_and_commercial_items_0".equals(obj)) {
                    return new M0(eVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_user_agreement_and_commercial_items is invalid. Received: " + obj);
            case 46:
                if ("layout/activity_user_settings_0".equals(obj)) {
                    return new O0(eVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_user_settings is invalid. Received: " + obj);
            case 47:
                if ("layout/activity_web_view_0".equals(obj)) {
                    return new Q0(eVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_web_view is invalid. Received: " + obj);
            case 48:
                if ("layout/activity_winning_entry_request_detail_0".equals(obj)) {
                    return new S0(eVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_winning_entry_request_detail is invalid. Received: " + obj);
            case 49:
                if ("layout/bottom_sheet_category_select_0".equals(obj)) {
                    return new U0(eVar, view);
                }
                throw new IllegalArgumentException("The tag for bottom_sheet_category_select is invalid. Received: " + obj);
            case 50:
                if ("layout/bottom_sheet_date_select_0".equals(obj)) {
                    return new W0(eVar, view);
                }
                throw new IllegalArgumentException("The tag for bottom_sheet_date_select is invalid. Received: " + obj);
            default:
                return null;
        }
    }

    private final ViewDataBinding e(e eVar, View view, int i, Object obj) {
        switch (i) {
            case 51:
                if ("layout/bottom_sheet_route_select_0".equals(obj)) {
                    return new Y0(eVar, view);
                }
                throw new IllegalArgumentException("The tag for bottom_sheet_route_select is invalid. Received: " + obj);
            case 52:
                if ("layout/bottom_sheet_route_step_detail_0".equals(obj)) {
                    return new C1955a1(eVar, view);
                }
                throw new IllegalArgumentException("The tag for bottom_sheet_route_step_detail is invalid. Received: " + obj);
            case 53:
                if ("layout/custom_all_night_day_time_0".equals(obj)) {
                    return new C1973c1(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for custom_all_night_day_time is invalid. Received: " + obj);
            case 54:
                if ("layout/custom_appear_animation_view_0".equals(obj)) {
                    return new C1991e1(eVar, view);
                }
                throw new IllegalArgumentException("The tag for custom_appear_animation_view is invalid. Received: " + obj);
            case 55:
                if ("layout/custom_attraction_detail_0".equals(obj)) {
                    return new C2009g1(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for custom_attraction_detail is invalid. Received: " + obj);
            case 56:
                if ("layout/custom_calendar_list_0".equals(obj)) {
                    return new C2027i1(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for custom_calendar_list is invalid. Received: " + obj);
            case 57:
                if ("layout/custom_clear_edit_text_0".equals(obj)) {
                    return new C2045k1(eVar, view);
                }
                throw new IllegalArgumentException("The tag for custom_clear_edit_text is invalid. Received: " + obj);
            case 58:
                if ("layout/custom_content_facility_view_0".equals(obj)) {
                    return new C2063m1(eVar, view);
                }
                throw new IllegalArgumentException("The tag for custom_content_facility_view is invalid. Received: " + obj);
            case 59:
                if ("layout/custom_credit_info_input_screen_0".equals(obj)) {
                    return new C2081o1(eVar, view);
                }
                throw new IllegalArgumentException("The tag for custom_credit_info_input_screen is invalid. Received: " + obj);
            case 60:
                if ("layout/custom_date_select_list_0".equals(obj)) {
                    return new C2099q1(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for custom_date_select_list is invalid. Received: " + obj);
            case 61:
                if ("layout/custom_entertainment_detail_0".equals(obj)) {
                    return new C2116s1(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for custom_entertainment_detail is invalid. Received: " + obj);
            case 62:
                if ("layout/custom_entry_request_select_0".equals(obj)) {
                    return new C2134u1(eVar, view);
                }
                throw new IllegalArgumentException("The tag for custom_entry_request_select is invalid. Received: " + obj);
            case 63:
                if ("layout/custom_entry_request_ticket_info_0".equals(obj)) {
                    return new C2152w1(eVar, view);
                }
                throw new IllegalArgumentException("The tag for custom_entry_request_ticket_info is invalid. Received: " + obj);
            case 64:
                if ("layout/custom_entry_request_time_0".equals(obj)) {
                    return new C2170y1(eVar, view);
                }
                throw new IllegalArgumentException("The tag for custom_entry_request_time is invalid. Received: " + obj);
            case 65:
                if ("layout/custom_experience_share_member_list_0".equals(obj)) {
                    return new A1(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for custom_experience_share_member_list is invalid. Received: " + obj);
            case 66:
                if ("layout/custom_facility_detail_top_0".equals(obj)) {
                    return new C1(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for custom_facility_detail_top is invalid. Received: " + obj);
            case 67:
                if ("layout/custom_facility_explanation_item_0".equals(obj)) {
                    return new E1(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for custom_facility_explanation_item is invalid. Received: " + obj);
            case 68:
                if ("layout/custom_facility_suspensions_0".equals(obj)) {
                    return new G1(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for custom_facility_suspensions is invalid. Received: " + obj);
            case 69:
                if ("layout/custom_facility_suspentions_detail_0".equals(obj)) {
                    return new I1(eVar, view);
                }
                throw new IllegalArgumentException("The tag for custom_facility_suspentions_detail is invalid. Received: " + obj);
            case 70:
                if ("layout/custom_fast_pass_info_0".equals(obj)) {
                    return new K1(eVar, view);
                }
                throw new IllegalArgumentException("The tag for custom_fast_pass_info is invalid. Received: " + obj);
            case 71:
                if ("layout/custom_fastpass_available_0".equals(obj)) {
                    return new M1(eVar, view);
                }
                throw new IllegalArgumentException("The tag for custom_fastpass_available is invalid. Received: " + obj);
            case 72:
                if ("layout/custom_fastpass_ticket_view_0".equals(obj)) {
                    return new O1(eVar, view);
                }
                throw new IllegalArgumentException("The tag for custom_fastpass_ticket_view is invalid. Received: " + obj);
            case 73:
                if ("layout/custom_greeting_detail_0".equals(obj)) {
                    return new Q1(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for custom_greeting_detail is invalid. Received: " + obj);
            case 74:
                if ("layout/custom_key_assign_icon_0".equals(obj)) {
                    return new S1(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for custom_key_assign_icon is invalid. Received: " + obj);
            case 75:
                if ("layout/custom_list_mode_layout_0".equals(obj)) {
                    return new U1(eVar, view);
                }
                throw new IllegalArgumentException("The tag for custom_list_mode_layout is invalid. Received: " + obj);
            case 76:
                if ("layout/custom_olc_web_view_error_0".equals(obj)) {
                    return new W1(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for custom_olc_web_view_error is invalid. Received: " + obj);
            case 77:
                if ("layout/custom_online_check_in_card_0".equals(obj)) {
                    return new Y1(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for custom_online_check_in_card is invalid. Received: " + obj);
            case ModuleDescriptor.MODULE_VERSION /* 78 */:
                if ("layout/custom_online_check_in_explanation_view_0".equals(obj)) {
                    return new C1956a2(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for custom_online_check_in_explanation_view is invalid. Received: " + obj);
            case 79:
                if ("layout/custom_online_check_in_group_toolbar_0".equals(obj)) {
                    return new C1974c2(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for custom_online_check_in_group_toolbar is invalid. Received: " + obj);
            case 80:
                if ("layout/custom_online_check_in_guide_0".equals(obj)) {
                    return new C1992e2(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for custom_online_check_in_guide is invalid. Received: " + obj);
            case 81:
                if ("layout/custom_online_check_in_guide_tab_0".equals(obj)) {
                    return new C2010g2(eVar, view);
                }
                throw new IllegalArgumentException("The tag for custom_online_check_in_guide_tab is invalid. Received: " + obj);
            case 82:
                if ("layout/custom_online_check_in_image_room_number_0".equals(obj)) {
                    return new C2028i2(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for custom_online_check_in_image_room_number is invalid. Received: " + obj);
            case 83:
                if ("layout/custom_online_check_in_information_list_0".equals(obj)) {
                    return new C2046k2(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for custom_online_check_in_information_list is invalid. Received: " + obj);
            case 84:
                if ("layout/custom_operating_hours_0".equals(obj)) {
                    return new C2064m2(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for custom_operating_hours is invalid. Received: " + obj);
            case 85:
                if ("layout/custom_order_content_confirmation_cd_0".equals(obj)) {
                    return new C2082o2(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for custom_order_content_confirmation_cd is invalid. Received: " + obj);
            case 86:
                if ("layout/custom_order_content_confirmation_download_0".equals(obj)) {
                    return new C2100q2(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for custom_order_content_confirmation_download is invalid. Received: " + obj);
            case 87:
                if ("layout/custom_payment_options_0".equals(obj)) {
                    return new C2117s2(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for custom_payment_options is invalid. Received: " + obj);
            case 88:
                if ("layout/custom_photo_detail_0".equals(obj)) {
                    return new C2135u2(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for custom_photo_detail is invalid. Received: " + obj);
            case 89:
                if ("layout/custom_premier_access_confirm_use_time_and_ticket_view_0".equals(obj)) {
                    return new C2153w2(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for custom_premier_access_confirm_use_time_and_ticket_view is invalid. Received: " + obj);
            case 90:
                if ("layout/custom_recommend_foods_card_0".equals(obj)) {
                    return new A2(eVar, view);
                }
                throw new IllegalArgumentException("The tag for custom_recommend_foods_card is invalid. Received: " + obj);
            case 91:
                if ("layout/custom_recommend_foods_card_list_0".equals(obj)) {
                    return new C2(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for custom_recommend_foods_card_list is invalid. Received: " + obj);
            case 92:
                if ("layout/custom_recommend_goods_card_0".equals(obj)) {
                    return new E2(eVar, view);
                }
                throw new IllegalArgumentException("The tag for custom_recommend_goods_card is invalid. Received: " + obj);
            case 93:
                if ("layout/custom_recommend_goods_card_list_0".equals(obj)) {
                    return new G2(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for custom_recommend_goods_card_list is invalid. Received: " + obj);
            case 94:
                if ("layout/custom_reservation_bbq_detail_0".equals(obj)) {
                    return new I2(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for custom_reservation_bbq_detail is invalid. Received: " + obj);
            case 95:
                if ("layout/custom_reservation_explanation_item_0".equals(obj)) {
                    return new K2(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for custom_reservation_explanation_item is invalid. Received: " + obj);
            case 96:
                if ("layout/custom_reservation_greeting_detail_0".equals(obj)) {
                    return new M2(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for custom_reservation_greeting_detail is invalid. Received: " + obj);
            case 97:
                if ("layout/custom_reservation_hotel_detail_0".equals(obj)) {
                    return new O2(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for custom_reservation_hotel_detail is invalid. Received: " + obj);
            case 98:
                if ("layout/custom_reservation_nehops_hotel_detail_0".equals(obj)) {
                    return new Q2(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for custom_reservation_nehops_hotel_detail is invalid. Received: " + obj);
            case 99:
                if ("layout/custom_reservation_programs_detail_0".equals(obj)) {
                    return new S2(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for custom_reservation_programs_detail is invalid. Received: " + obj);
            case 100:
                if ("layout/custom_reservation_restaurant_detail_0".equals(obj)) {
                    return new U2(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for custom_reservation_restaurant_detail is invalid. Received: " + obj);
            default:
                return null;
        }
    }

    private final ViewDataBinding f(e eVar, View view, int i, Object obj) {
        switch (i) {
            case 101:
                if ("layout/custom_reservation_show_detail_0".equals(obj)) {
                    return new W2(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for custom_reservation_show_detail is invalid. Received: " + obj);
            case 102:
                if ("layout/custom_reservation_show_restaurant_detail_0".equals(obj)) {
                    return new Y2(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for custom_reservation_show_restaurant_detail is invalid. Received: " + obj);
            case 103:
                if ("layout/custom_restaurant_detail_0".equals(obj)) {
                    return new C1957a3(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for custom_restaurant_detail is invalid. Received: " + obj);
            case 104:
                if ("layout/custom_select_area_0".equals(obj)) {
                    return new C1975c3(eVar, view);
                }
                throw new IllegalArgumentException("The tag for custom_select_area is invalid. Received: " + obj);
            case 105:
                if ("layout/custom_select_duration_time_0".equals(obj)) {
                    return new C1993e3(eVar, view);
                }
                throw new IllegalArgumentException("The tag for custom_select_duration_time is invalid. Received: " + obj);
            case 106:
                if ("layout/custom_service_detail_0".equals(obj)) {
                    return new C2011g3(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for custom_service_detail is invalid. Received: " + obj);
            case 107:
                if ("layout/custom_shop_detail_0".equals(obj)) {
                    return new C2029i3(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for custom_shop_detail is invalid. Received: " + obj);
            case 108:
                if ("layout/custom_show_place_seat_explanation_item_0".equals(obj)) {
                    return new C2047k3(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for custom_show_place_seat_explanation_item is invalid. Received: " + obj);
            case 109:
                if ("layout/custom_show_seat_explanation_item_0".equals(obj)) {
                    return new C2065m3(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for custom_show_seat_explanation_item is invalid. Received: " + obj);
            case 110:
                if ("layout/custom_smart_check_in_video_0".equals(obj)) {
                    return new C2083o3(eVar, view);
                }
                throw new IllegalArgumentException("The tag for custom_smart_check_in_video is invalid. Received: " + obj);
            case 111:
                if ("layout/custom_snapphoto_detail_0".equals(obj)) {
                    return new C2101q3(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for custom_snapphoto_detail is invalid. Received: " + obj);
            case 112:
                if ("layout/custom_spotlight_item_0".equals(obj)) {
                    return new C2118s3(eVar, view);
                }
                throw new IllegalArgumentException("The tag for custom_spotlight_item is invalid. Received: " + obj);
            case 113:
                if ("layout/custom_standby_pass_time_select_item_0".equals(obj)) {
                    return new C2136u3(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for custom_standby_pass_time_select_item is invalid. Received: " + obj);
            case 114:
                if ("layout/custom_ticket_detail_0".equals(obj)) {
                    return new C2172y3(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for custom_ticket_detail is invalid. Received: " + obj);
            case 115:
                if ("layout/custom_ticket_detail_back_0".equals(obj)) {
                    return new C2154w3(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for custom_ticket_detail_back is invalid. Received: " + obj);
            case 116:
                if ("layout/custom_ticket_detail_list_0".equals(obj)) {
                    return new A3(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for custom_ticket_detail_list is invalid. Received: " + obj);
            case 117:
                if ("layout/custom_ticket_detail_notice_0".equals(obj)) {
                    return new C3(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for custom_ticket_detail_notice is invalid. Received: " + obj);
            case 118:
                if ("layout/custom_ticket_pager_0".equals(obj)) {
                    return new E3(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for custom_ticket_pager is invalid. Received: " + obj);
            case 119:
                if ("layout/custom_time_layout_0".equals(obj)) {
                    return new G3(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for custom_time_layout is invalid. Received: " + obj);
            case 120:
                if ("layout/custom_time_select_caution_0".equals(obj)) {
                    return new I3(eVar, view);
                }
                throw new IllegalArgumentException("The tag for custom_time_select_caution is invalid. Received: " + obj);
            case 121:
                if ("layout/custom_time_select_header_0".equals(obj)) {
                    return new K3(eVar, view);
                }
                throw new IllegalArgumentException("The tag for custom_time_select_header is invalid. Received: " + obj);
            case 122:
                if ("layout/custom_tutorial_0".equals(obj)) {
                    return new M3(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for custom_tutorial is invalid. Received: " + obj);
            case 123:
                if ("layout/custom_use_ticket_view_0".equals(obj)) {
                    return new O3(eVar, view);
                }
                throw new IllegalArgumentException("The tag for custom_use_ticket_view is invalid. Received: " + obj);
            case 124:
                if ("layout/custom_user_id_edit_layout_0".equals(obj)) {
                    return new Q3(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for custom_user_id_edit_layout is invalid. Received: " + obj);
            case 125:
                if ("layout/custom_user_password_edit_layout_0".equals(obj)) {
                    return new S3(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for custom_user_password_edit_layout is invalid. Received: " + obj);
            case 126:
                if ("layout/dialog_before_login_0".equals(obj)) {
                    return new U3(eVar, view);
                }
                throw new IllegalArgumentException("The tag for dialog_before_login is invalid. Received: " + obj);
            case 127:
                if ("layout/dialog_content_selection_confirm_0".equals(obj)) {
                    return new W3(eVar, view);
                }
                throw new IllegalArgumentException("The tag for dialog_content_selection_confirm is invalid. Received: " + obj);
            case 128:
                if ("layout/dialog_loading_blur_0".equals(obj)) {
                    return new Y3(eVar, view);
                }
                throw new IllegalArgumentException("The tag for dialog_loading_blur is invalid. Received: " + obj);
            case 129:
                if ("layout/dialog_olc_realtime_blur_0".equals(obj)) {
                    return new C1958a4(eVar, view);
                }
                throw new IllegalArgumentException("The tag for dialog_olc_realtime_blur is invalid. Received: " + obj);
            case 130:
                if ("layout/dialog_olc_scrollable_blur_0".equals(obj)) {
                    return new C1976c4(eVar, view);
                }
                throw new IllegalArgumentException("The tag for dialog_olc_scrollable_blur is invalid. Received: " + obj);
            case 131:
                if ("layout/dialog_photo_delivery_destination_0".equals(obj)) {
                    return new C1994e4(eVar, view);
                }
                throw new IllegalArgumentException("The tag for dialog_photo_delivery_destination is invalid. Received: " + obj);
            case 132:
                if ("layout/dialog_photo_download_0".equals(obj)) {
                    return new C2012g4(eVar, view);
                }
                throw new IllegalArgumentException("The tag for dialog_photo_download is invalid. Received: " + obj);
            case 133:
                if ("layout/dialog_ride_shot_auto_link_confirmation_0".equals(obj)) {
                    return new C2030i4(eVar, view);
                }
                throw new IllegalArgumentException("The tag for dialog_ride_shot_auto_link_confirmation is invalid. Received: " + obj);
            case 134:
                if ("layout/dialog_ride_shot_auto_photo_confirm_0".equals(obj)) {
                    return new C2048k4(eVar, view);
                }
                throw new IllegalArgumentException("The tag for dialog_ride_shot_auto_photo_confirm is invalid. Received: " + obj);
            case 135:
                if ("layout/dialog_ride_shot_photo_confirm_0".equals(obj)) {
                    return new C2066m4(eVar, view);
                }
                throw new IllegalArgumentException("The tag for dialog_ride_shot_photo_confirm is invalid. Received: " + obj);
            case 136:
                if ("layout/dialog_seat_select_0".equals(obj)) {
                    return new C2084o4(eVar, view);
                }
                throw new IllegalArgumentException("The tag for dialog_seat_select is invalid. Received: " + obj);
            case 137:
                if ("layout/dialog_sort_type_select_0".equals(obj)) {
                    return new C2102q4(eVar, view);
                }
                throw new IllegalArgumentException("The tag for dialog_sort_type_select is invalid. Received: " + obj);
            case 138:
                if ("layout/dialog_take_over_0".equals(obj)) {
                    return new C2119s4(eVar, view);
                }
                throw new IllegalArgumentException("The tag for dialog_take_over is invalid. Received: " + obj);
            case 139:
                if ("layout/dialog_take_over_palpalooza_0".equals(obj)) {
                    return new C2137u4(eVar, view);
                }
                throw new IllegalArgumentException("The tag for dialog_take_over_palpalooza is invalid. Received: " + obj);
            case 140:
                if ("layout/fragment_assign_0".equals(obj)) {
                    return new C2155w4(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_assign is invalid. Received: " + obj);
            case 141:
                if ("layout/fragment_attention_0".equals(obj)) {
                    return new C2173y4(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_attention is invalid. Received: " + obj);
            case 142:
                if ("layout/fragment_attraction_detail_0".equals(obj)) {
                    return new A4(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_attraction_detail is invalid. Received: " + obj);
            case 143:
                if ("layout/fragment_authorize_web_view_0".equals(obj)) {
                    return new C4(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_authorize_web_view is invalid. Received: " + obj);
            case 144:
                if ("layout/fragment_barcode_scan_0".equals(obj)) {
                    return new E4(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_barcode_scan is invalid. Received: " + obj);
            case 145:
                if ("layout/fragment_check_in_0".equals(obj)) {
                    return new G4(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_check_in is invalid. Received: " + obj);
            case 146:
                if ("layout/fragment_content_conflict_0".equals(obj)) {
                    return new I4(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_content_conflict is invalid. Received: " + obj);
            case 147:
                if ("layout/fragment_content_time_select_0".equals(obj)) {
                    return new K4(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_content_time_select is invalid. Received: " + obj);
            case 148:
                if ("layout/fragment_convenience_store_prepaid_0".equals(obj)) {
                    return new M4(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_convenience_store_prepaid is invalid. Received: " + obj);
            case 149:
                if ("layout/fragment_delivery_time_0".equals(obj)) {
                    return new O4(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_delivery_time is invalid. Received: " + obj);
            case 150:
                if ("layout/fragment_entertainment_detail_0".equals(obj)) {
                    return new Q4(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_entertainment_detail is invalid. Received: " + obj);
            default:
                return null;
        }
    }

    private final ViewDataBinding g(e eVar, View view, int i, Object obj) {
        switch (i) {
            case 151:
                if ("layout/fragment_entry_request_confirm_0".equals(obj)) {
                    return new S4(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_entry_request_confirm is invalid. Received: " + obj);
            case 152:
                if ("layout/fragment_entry_request_conflict_0".equals(obj)) {
                    return new U4(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_entry_request_conflict is invalid. Received: " + obj);
            case 153:
                if ("layout/fragment_entry_request_detail_0".equals(obj)) {
                    return new W4(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_entry_request_detail is invalid. Received: " + obj);
            case 154:
                if ("layout/fragment_entry_request_pre_confirm_0".equals(obj)) {
                    return new Y4(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_entry_request_pre_confirm is invalid. Received: " + obj);
            case 155:
                if ("layout/fragment_entry_request_select_0".equals(obj)) {
                    return new C1959a5(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_entry_request_select is invalid. Received: " + obj);
            case 156:
                if ("layout/fragment_entry_request_ticket_confirm_0".equals(obj)) {
                    return new C1977c5(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_entry_request_ticket_confirm is invalid. Received: " + obj);
            case 157:
                if ("layout/fragment_entry_request_ticket_select_0".equals(obj)) {
                    return new C1995e5(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_entry_request_ticket_select is invalid. Received: " + obj);
            case 158:
                if ("layout/fragment_entry_request_time_select_0".equals(obj)) {
                    return new C2013g5(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_entry_request_time_select is invalid. Received: " + obj);
            case 159:
                if ("layout/fragment_experience_share_group_member_list_0".equals(obj)) {
                    return new C2031i5(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_experience_share_group_member_list is invalid. Received: " + obj);
            case 160:
                if ("layout/fragment_experience_share_room_key_user_list_0".equals(obj)) {
                    return new C2049k5(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_experience_share_room_key_user_list is invalid. Received: " + obj);
            case 161:
                if ("layout/fragment_experience_share_room_key_user_select_0".equals(obj)) {
                    return new C2067m5(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_experience_share_room_key_user_select is invalid. Received: " + obj);
            case 162:
                if ("layout/fragment_facility_detail_0".equals(obj)) {
                    return new C2085o5(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_facility_detail is invalid. Received: " + obj);
            case 163:
                if ("layout/fragment_facility_select_0".equals(obj)) {
                    return new C2103q5(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_facility_select is invalid. Received: " + obj);
            case 164:
                if ("layout/fragment_fastpass_confirm_0".equals(obj)) {
                    return new C2120s5(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_fastpass_confirm is invalid. Received: " + obj);
            case 165:
                if ("layout/fragment_greeting_detail_0".equals(obj)) {
                    return new C2138u5(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_greeting_detail is invalid. Received: " + obj);
            case 166:
                if ("layout/fragment_how_to_use_online_check_in_0".equals(obj)) {
                    return new C2156w5(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_how_to_use_online_check_in is invalid. Received: " + obj);
            case 167:
                if ("layout/fragment_main_map_0".equals(obj)) {
                    return new C2174y5(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_main_map is invalid. Received: " + obj);
            case 168:
                if ("layout/fragment_minimum_attend_0".equals(obj)) {
                    return new A5(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_minimum_attend is invalid. Received: " + obj);
            case 169:
                if ("layout/fragment_online_check_in_guide_0".equals(obj)) {
                    return new C5(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_online_check_in_guide is invalid. Received: " + obj);
            case 170:
                if ("layout/fragment_online_check_in_information_0".equals(obj)) {
                    return new E5(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_online_check_in_information is invalid. Received: " + obj);
            case 171:
                if ("layout/fragment_online_check_in_notice_0".equals(obj)) {
                    return new G5(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_online_check_in_notice is invalid. Received: " + obj);
            case 172:
                if ("layout/fragment_online_photo_cd_label_0".equals(obj)) {
                    return new I5(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_online_photo_cd_label is invalid. Received: " + obj);
            case 173:
                if ("layout/fragment_order_complete_0".equals(obj)) {
                    return new K5(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_order_complete is invalid. Received: " + obj);
            case 174:
                if ("layout/fragment_order_confirmation_0".equals(obj)) {
                    return new M5(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_order_confirmation is invalid. Received: " + obj);
            case 175:
                if ("layout/fragment_order_detail_0".equals(obj)) {
                    return new O5(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_order_detail is invalid. Received: " + obj);
            case 176:
                if ("layout/fragment_order_fixing_0".equals(obj)) {
                    return new Q5(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_order_fixing is invalid. Received: " + obj);
            case 177:
                if ("layout/fragment_payment_delivery_target_0".equals(obj)) {
                    return new S5(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_payment_delivery_target is invalid. Received: " + obj);
            case 178:
                if ("layout/fragment_payment_methods_change_0".equals(obj)) {
                    return new U5(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_payment_methods_change is invalid. Received: " + obj);
            case 179:
                if ("layout/fragment_photo_list_0".equals(obj)) {
                    return new W5(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_photo_list is invalid. Received: " + obj);
            case 180:
                if ("layout/fragment_photo_map_0".equals(obj)) {
                    return new Y5(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_photo_map is invalid. Received: " + obj);
            case 181:
                if ("layout/fragment_photo_map_list_0".equals(obj)) {
                    return new C1960a6(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_photo_map_list is invalid. Received: " + obj);
            case 182:
                if ("layout/fragment_photo_purchase_history_list_0".equals(obj)) {
                    return new C1978c6(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_photo_purchase_history_list is invalid. Received: " + obj);
            case 183:
                if ("layout/fragment_premier_access_confirm_screen_0".equals(obj)) {
                    return new C1996e6(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_premier_access_confirm_screen is invalid. Received: " + obj);
            case 184:
                if ("layout/fragment_premier_access_purchase_agreement_0".equals(obj)) {
                    return new C2014g6(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_premier_access_purchase_agreement is invalid. Received: " + obj);
            case 185:
                if ("layout/fragment_premier_access_select_area_0".equals(obj)) {
                    return new C2032i6(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_premier_access_select_area is invalid. Received: " + obj);
            case 186:
                if ("layout/fragment_premier_access_select_child_seat_0".equals(obj)) {
                    return new C2050k6(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_premier_access_select_child_seat is invalid. Received: " + obj);
            case 187:
                if ("layout/fragment_premier_access_select_duration_0".equals(obj)) {
                    return new C2068m6(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_premier_access_select_duration is invalid. Received: " + obj);
            case 188:
                if ("layout/fragment_premier_access_ticket_confirm_0".equals(obj)) {
                    return new C2086o6(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_premier_access_ticket_confirm is invalid. Received: " + obj);
            case 189:
                if ("layout/fragment_priority_pass_confirm_screen_0".equals(obj)) {
                    return new C2104q6(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_priority_pass_confirm_screen is invalid. Received: " + obj);
            case 190:
                if ("layout/fragment_ride_shot_scan_0".equals(obj)) {
                    return new C2121s6(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_ride_shot_scan is invalid. Received: " + obj);
            case 191:
                if ("layout/fragment_smart_key_0".equals(obj)) {
                    return new C2139u6(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_smart_key is invalid. Received: " + obj);
            case 192:
                if ("layout/fragment_standby_pass_ticket_confirm_0".equals(obj)) {
                    return new C2157w6(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_standby_pass_ticket_confirm is invalid. Received: " + obj);
            case 193:
                if ("layout/fragment_ticket_select_0".equals(obj)) {
                    return new C2175y6(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_ticket_select is invalid. Received: " + obj);
            case 194:
                if ("layout/fragment_unlock_tutorial_0".equals(obj)) {
                    return new A6(eVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_unlock_tutorial is invalid. Received: " + obj);
            case 195:
                if ("layout/layout_content_conflict_0".equals(obj)) {
                    return new C6(eVar, view);
                }
                throw new IllegalArgumentException("The tag for layout_content_conflict is invalid. Received: " + obj);
            case 196:
                if ("layout/layout_facilty_suspensions_0".equals(obj)) {
                    return new E6(eVar, view);
                }
                throw new IllegalArgumentException("The tag for layout_facilty_suspensions is invalid. Received: " + obj);
            case 197:
                if ("layout/layout_guide_time_0".equals(obj)) {
                    return new G6(eVar, view);
                }
                throw new IllegalArgumentException("The tag for layout_guide_time is invalid. Received: " + obj);
            case 198:
                if ("layout/list_item_attraction_0".equals(obj)) {
                    return new K6(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for list_item_attraction is invalid. Received: " + obj);
            case 199:
                if ("layout/list_item_avatar_0".equals(obj)) {
                    return new M6(eVar, view);
                }
                throw new IllegalArgumentException("The tag for list_item_avatar is invalid. Received: " + obj);
            case 200:
                if ("layout/list_item_bottom_sheet_category_select_view_0".equals(obj)) {
                    return new O6(eVar, view);
                }
                throw new IllegalArgumentException("The tag for list_item_bottom_sheet_category_select_view is invalid. Received: " + obj);
            default:
                return null;
        }
    }

    private final ViewDataBinding h(e eVar, View view, int i, Object obj) {
        switch (i) {
            case 201:
                if ("layout/list_item_card_attraction_0".equals(obj)) {
                    return new Q6(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for list_item_card_attraction is invalid. Received: " + obj);
            case 202:
                if ("layout/list_item_card_greeting_0".equals(obj)) {
                    return new S6(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for list_item_card_greeting is invalid. Received: " + obj);
            case 203:
                if ("layout/list_item_card_snapphoto_0".equals(obj)) {
                    return new U6(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for list_item_card_snapphoto is invalid. Received: " + obj);
            case 204:
                if ("layout/list_item_data_utilization_0".equals(obj)) {
                    return new W6(eVar, view);
                }
                throw new IllegalArgumentException("The tag for list_item_data_utilization is invalid. Received: " + obj);
            case 205:
                if ("layout/list_item_date_select_bottom_sheet_0".equals(obj)) {
                    return new Y6(eVar, view);
                }
                throw new IllegalArgumentException("The tag for list_item_date_select_bottom_sheet is invalid. Received: " + obj);
            case 206:
                if ("layout/list_item_experience_share_0".equals(obj)) {
                    return new C1961a7(eVar, view);
                }
                throw new IllegalArgumentException("The tag for list_item_experience_share is invalid. Received: " + obj);
            case 207:
                if ("layout/list_item_experience_share_group_member_0".equals(obj)) {
                    return new C1979c7(eVar, view);
                }
                throw new IllegalArgumentException("The tag for list_item_experience_share_group_member is invalid. Received: " + obj);
            case 208:
                if ("layout/list_item_experience_share_member_0".equals(obj)) {
                    return new C1997e7(eVar, view);
                }
                throw new IllegalArgumentException("The tag for list_item_experience_share_member is invalid. Received: " + obj);
            case 209:
                if ("layout/list_item_experience_share_room_key_select_0".equals(obj)) {
                    return new C2015g7(eVar, view);
                }
                throw new IllegalArgumentException("The tag for list_item_experience_share_room_key_select is invalid. Received: " + obj);
            case 210:
                if ("layout/list_item_experience_share_room_key_select_section_header_0".equals(obj)) {
                    return new C2033i7(eVar, view);
                }
                throw new IllegalArgumentException("The tag for list_item_experience_share_room_key_select_section_header is invalid. Received: " + obj);
            case 211:
                if ("layout/list_item_experience_share_room_key_user_0".equals(obj)) {
                    return new C2051k7(eVar, view);
                }
                throw new IllegalArgumentException("The tag for list_item_experience_share_room_key_user is invalid. Received: " + obj);
            case 212:
                if ("layout/list_item_experience_share_room_key_user_header_0".equals(obj)) {
                    return new C2069m7(eVar, view);
                }
                throw new IllegalArgumentException("The tag for list_item_experience_share_room_key_user_header is invalid. Received: " + obj);
            case 213:
                if ("layout/list_item_future_multi_assignable_member_0".equals(obj)) {
                    return new C2087o7(eVar, view);
                }
                throw new IllegalArgumentException("The tag for list_item_future_multi_assignable_member is invalid. Received: " + obj);
            case 214:
                if ("layout/list_item_future_multi_assignable_member_header_0".equals(obj)) {
                    return new C2105q7(eVar, view);
                }
                throw new IllegalArgumentException("The tag for list_item_future_multi_assignable_member_header is invalid. Received: " + obj);
            case 215:
                if ("layout/list_item_greeting_0".equals(obj)) {
                    return new C2122s7(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for list_item_greeting is invalid. Received: " + obj);
            case 216:
                if ("layout/list_item_minimum_attend_route_list_sub_header_0".equals(obj)) {
                    return new C2140u7(eVar, view);
                }
                throw new IllegalArgumentException("The tag for list_item_minimum_attend_route_list_sub_header is invalid. Received: " + obj);
            case 217:
                if ("layout/list_item_my_data_utilization_0".equals(obj)) {
                    return new C2158w7(eVar, view);
                }
                throw new IllegalArgumentException("The tag for list_item_my_data_utilization is invalid. Received: " + obj);
            case 218:
                if ("layout/list_item_my_online_photo_0".equals(obj)) {
                    return new C2176y7(eVar, view);
                }
                throw new IllegalArgumentException("The tag for list_item_my_online_photo is invalid. Received: " + obj);
            case 219:
                if ("layout/list_item_online_check_in_information_guide_0".equals(obj)) {
                    return new A7(eVar, view);
                }
                throw new IllegalArgumentException("The tag for list_item_online_check_in_information_guide is invalid. Received: " + obj);
            case 220:
                if ("layout/list_item_online_check_in_information_notice_0".equals(obj)) {
                    return new C7(eVar, view);
                }
                throw new IllegalArgumentException("The tag for list_item_online_check_in_information_notice is invalid. Received: " + obj);
            case 221:
                if ("layout/list_item_online_check_in_room_info_0".equals(obj)) {
                    return new E7(eVar, view);
                }
                throw new IllegalArgumentException("The tag for list_item_online_check_in_room_info is invalid. Received: " + obj);
            case 222:
                if ("layout/list_item_online_check_in_route_0".equals(obj)) {
                    return new G7(eVar, view);
                }
                throw new IllegalArgumentException("The tag for list_item_online_check_in_route is invalid. Received: " + obj);
            case 223:
                if ("layout/list_item_online_check_in_route_empty_0".equals(obj)) {
                    return new I7(eVar, view);
                }
                throw new IllegalArgumentException("The tag for list_item_online_check_in_route_empty is invalid. Received: " + obj);
            case 224:
                if ("layout/list_item_photo_list_card_0".equals(obj)) {
                    return new K7(eVar, view);
                }
                throw new IllegalArgumentException("The tag for list_item_photo_list_card is invalid. Received: " + obj);
            case 225:
                if ("layout/list_item_photo_list_header_0".equals(obj)) {
                    return new M7(eVar, view);
                }
                throw new IllegalArgumentException("The tag for list_item_photo_list_header is invalid. Received: " + obj);
            case 226:
                if ("layout/list_item_photo_list_large_0".equals(obj)) {
                    return new O7(eVar, view);
                }
                throw new IllegalArgumentException("The tag for list_item_photo_list_large is invalid. Received: " + obj);
            case 227:
                if ("layout/list_item_photo_list_sub_header_0".equals(obj)) {
                    return new Q7(eVar, view);
                }
                throw new IllegalArgumentException("The tag for list_item_photo_list_sub_header is invalid. Received: " + obj);
            case 228:
                if ("layout/list_item_route_select_0".equals(obj)) {
                    return new S7(eVar, view);
                }
                throw new IllegalArgumentException("The tag for list_item_route_select is invalid. Received: " + obj);
            case 229:
                if ("layout/list_item_snapphoto_0".equals(obj)) {
                    return new U7(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for list_item_snapphoto is invalid. Received: " + obj);
            case 230:
                if ("layout/list_item_standby_pass_time_select_item_time_range_0".equals(obj)) {
                    return new W7(eVar, view);
                }
                throw new IllegalArgumentException("The tag for list_item_standby_pass_time_select_item_time_range is invalid. Received: " + obj);
            case 231:
                if ("layout/view_photo_card_0".equals(obj)) {
                    return new Z7(eVar, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for view_photo_card is invalid. Received: " + obj);
            default:
                return null;
        }
    }

    public List<d> a() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        return arrayList;
    }

    public ViewDataBinding b(e eVar, View view, int i) {
        int i2 = a.get(i);
        if (i2 <= 0) {
            return null;
        }
        Object tag = view.getTag();
        if (tag == null) {
            throw new RuntimeException("view must have a tag");
        }
        int i3 = (i2 - 1) / 50;
        if (i3 == 0) {
            return d(eVar, view, i2, tag);
        }
        if (i3 == 1) {
            return e(eVar, view, i2, tag);
        }
        if (i3 == 2) {
            return f(eVar, view, i2, tag);
        }
        if (i3 == 3) {
            return g(eVar, view, i2, tag);
        }
        if (i3 != 4) {
            return null;
        }
        return h(eVar, view, i2, tag);
    }

    public ViewDataBinding c(e eVar, View[] viewArr, int i) {
        int i2;
        if (viewArr != null && viewArr.length != 0 && (i2 = a.get(i)) > 0) {
            Object tag = viewArr[0].getTag();
            if (tag == null) {
                throw new RuntimeException("view must have a tag");
            }
            if (i2 == 55) {
                if ("layout/custom_attraction_detail_0".equals(tag)) {
                    return new C2009g1(eVar, viewArr);
                }
                throw new IllegalArgumentException("The tag for custom_attraction_detail is invalid. Received: " + tag);
            }
            if (i2 == 56) {
                if ("layout/custom_calendar_list_0".equals(tag)) {
                    return new C2027i1(eVar, viewArr);
                }
                throw new IllegalArgumentException("The tag for custom_calendar_list is invalid. Received: " + tag);
            }
            if (i2 == 60) {
                if ("layout/custom_date_select_list_0".equals(tag)) {
                    return new C2099q1(eVar, viewArr);
                }
                throw new IllegalArgumentException("The tag for custom_date_select_list is invalid. Received: " + tag);
            }
            if (i2 == 61) {
                if ("layout/custom_entertainment_detail_0".equals(tag)) {
                    return new C2116s1(eVar, viewArr);
                }
                throw new IllegalArgumentException("The tag for custom_entertainment_detail is invalid. Received: " + tag);
            }
            if (i2 == 73) {
                if ("layout/custom_greeting_detail_0".equals(tag)) {
                    return new Q1(eVar, viewArr);
                }
                throw new IllegalArgumentException("The tag for custom_greeting_detail is invalid. Received: " + tag);
            }
            if (i2 == 74) {
                if ("layout/custom_key_assign_icon_0".equals(tag)) {
                    return new S1(eVar, viewArr);
                }
                throw new IllegalArgumentException("The tag for custom_key_assign_icon is invalid. Received: " + tag);
            }
            if (i2 == 124) {
                if ("layout/custom_user_id_edit_layout_0".equals(tag)) {
                    return new Q3(eVar, viewArr);
                }
                throw new IllegalArgumentException("The tag for custom_user_id_edit_layout is invalid. Received: " + tag);
            }
            if (i2 == 125) {
                if ("layout/custom_user_password_edit_layout_0".equals(tag)) {
                    return new S3(eVar, viewArr);
                }
                throw new IllegalArgumentException("The tag for custom_user_password_edit_layout is invalid. Received: " + tag);
            }
            switch (i2) {
                case 53:
                    if ("layout/custom_all_night_day_time_0".equals(tag)) {
                        return new C1973c1(eVar, viewArr);
                    }
                    throw new IllegalArgumentException("The tag for custom_all_night_day_time is invalid. Received: " + tag);
                case 91:
                    if ("layout/custom_recommend_foods_card_list_0".equals(tag)) {
                        return new C2(eVar, viewArr);
                    }
                    throw new IllegalArgumentException("The tag for custom_recommend_foods_card_list is invalid. Received: " + tag);
                case 93:
                    if ("layout/custom_recommend_goods_card_list_0".equals(tag)) {
                        return new G2(eVar, viewArr);
                    }
                    throw new IllegalArgumentException("The tag for custom_recommend_goods_card_list is invalid. Received: " + tag);
                case 94:
                    if ("layout/custom_reservation_bbq_detail_0".equals(tag)) {
                        return new I2(eVar, viewArr);
                    }
                    throw new IllegalArgumentException("The tag for custom_reservation_bbq_detail is invalid. Received: " + tag);
                case 95:
                    if ("layout/custom_reservation_explanation_item_0".equals(tag)) {
                        return new K2(eVar, viewArr);
                    }
                    throw new IllegalArgumentException("The tag for custom_reservation_explanation_item is invalid. Received: " + tag);
                case 96:
                    if ("layout/custom_reservation_greeting_detail_0".equals(tag)) {
                        return new M2(eVar, viewArr);
                    }
                    throw new IllegalArgumentException("The tag for custom_reservation_greeting_detail is invalid. Received: " + tag);
                case 97:
                    if ("layout/custom_reservation_hotel_detail_0".equals(tag)) {
                        return new O2(eVar, viewArr);
                    }
                    throw new IllegalArgumentException("The tag for custom_reservation_hotel_detail is invalid. Received: " + tag);
                case 98:
                    if ("layout/custom_reservation_nehops_hotel_detail_0".equals(tag)) {
                        return new Q2(eVar, viewArr);
                    }
                    throw new IllegalArgumentException("The tag for custom_reservation_nehops_hotel_detail is invalid. Received: " + tag);
                case 99:
                    if ("layout/custom_reservation_programs_detail_0".equals(tag)) {
                        return new S2(eVar, viewArr);
                    }
                    throw new IllegalArgumentException("The tag for custom_reservation_programs_detail is invalid. Received: " + tag);
                case 100:
                    if ("layout/custom_reservation_restaurant_detail_0".equals(tag)) {
                        return new U2(eVar, viewArr);
                    }
                    throw new IllegalArgumentException("The tag for custom_reservation_restaurant_detail is invalid. Received: " + tag);
                case 101:
                    if ("layout/custom_reservation_show_detail_0".equals(tag)) {
                        return new W2(eVar, viewArr);
                    }
                    throw new IllegalArgumentException("The tag for custom_reservation_show_detail is invalid. Received: " + tag);
                case 102:
                    if ("layout/custom_reservation_show_restaurant_detail_0".equals(tag)) {
                        return new Y2(eVar, viewArr);
                    }
                    throw new IllegalArgumentException("The tag for custom_reservation_show_restaurant_detail is invalid. Received: " + tag);
                case 103:
                    if ("layout/custom_restaurant_detail_0".equals(tag)) {
                        return new C1957a3(eVar, viewArr);
                    }
                    throw new IllegalArgumentException("The tag for custom_restaurant_detail is invalid. Received: " + tag);
                case 111:
                    if ("layout/custom_snapphoto_detail_0".equals(tag)) {
                        return new C2101q3(eVar, viewArr);
                    }
                    throw new IllegalArgumentException("The tag for custom_snapphoto_detail is invalid. Received: " + tag);
                case 122:
                    if ("layout/custom_tutorial_0".equals(tag)) {
                        return new M3(eVar, viewArr);
                    }
                    throw new IllegalArgumentException("The tag for custom_tutorial is invalid. Received: " + tag);
                case 198:
                    if ("layout/list_item_attraction_0".equals(tag)) {
                        return new K6(eVar, viewArr);
                    }
                    throw new IllegalArgumentException("The tag for list_item_attraction is invalid. Received: " + tag);
                case 201:
                    if ("layout/list_item_card_attraction_0".equals(tag)) {
                        return new Q6(eVar, viewArr);
                    }
                    throw new IllegalArgumentException("The tag for list_item_card_attraction is invalid. Received: " + tag);
                case 202:
                    if ("layout/list_item_card_greeting_0".equals(tag)) {
                        return new S6(eVar, viewArr);
                    }
                    throw new IllegalArgumentException("The tag for list_item_card_greeting is invalid. Received: " + tag);
                case 203:
                    if ("layout/list_item_card_snapphoto_0".equals(tag)) {
                        return new U6(eVar, viewArr);
                    }
                    throw new IllegalArgumentException("The tag for list_item_card_snapphoto is invalid. Received: " + tag);
                case 215:
                    if ("layout/list_item_greeting_0".equals(tag)) {
                        return new C2122s7(eVar, viewArr);
                    }
                    throw new IllegalArgumentException("The tag for list_item_greeting is invalid. Received: " + tag);
                case 229:
                    if ("layout/list_item_snapphoto_0".equals(tag)) {
                        return new U7(eVar, viewArr);
                    }
                    throw new IllegalArgumentException("The tag for list_item_snapphoto is invalid. Received: " + tag);
                case 231:
                    if ("layout/view_photo_card_0".equals(tag)) {
                        return new Z7(eVar, viewArr);
                    }
                    throw new IllegalArgumentException("The tag for view_photo_card is invalid. Received: " + tag);
                default:
                    switch (i2) {
                        case 65:
                            if ("layout/custom_experience_share_member_list_0".equals(tag)) {
                                return new A1(eVar, viewArr);
                            }
                            throw new IllegalArgumentException("The tag for custom_experience_share_member_list is invalid. Received: " + tag);
                        case 66:
                            if ("layout/custom_facility_detail_top_0".equals(tag)) {
                                return new C1(eVar, viewArr);
                            }
                            throw new IllegalArgumentException("The tag for custom_facility_detail_top is invalid. Received: " + tag);
                        case 67:
                            if ("layout/custom_facility_explanation_item_0".equals(tag)) {
                                return new E1(eVar, viewArr);
                            }
                            throw new IllegalArgumentException("The tag for custom_facility_explanation_item is invalid. Received: " + tag);
                        case 68:
                            if ("layout/custom_facility_suspensions_0".equals(tag)) {
                                return new G1(eVar, viewArr);
                            }
                            throw new IllegalArgumentException("The tag for custom_facility_suspensions is invalid. Received: " + tag);
                        default:
                            switch (i2) {
                                case 76:
                                    if ("layout/custom_olc_web_view_error_0".equals(tag)) {
                                        return new W1(eVar, viewArr);
                                    }
                                    throw new IllegalArgumentException("The tag for custom_olc_web_view_error is invalid. Received: " + tag);
                                case 77:
                                    if ("layout/custom_online_check_in_card_0".equals(tag)) {
                                        return new Y1(eVar, viewArr);
                                    }
                                    throw new IllegalArgumentException("The tag for custom_online_check_in_card is invalid. Received: " + tag);
                                case ModuleDescriptor.MODULE_VERSION /* 78 */:
                                    if ("layout/custom_online_check_in_explanation_view_0".equals(tag)) {
                                        return new C1956a2(eVar, viewArr);
                                    }
                                    throw new IllegalArgumentException("The tag for custom_online_check_in_explanation_view is invalid. Received: " + tag);
                                case 79:
                                    if ("layout/custom_online_check_in_group_toolbar_0".equals(tag)) {
                                        return new C1974c2(eVar, viewArr);
                                    }
                                    throw new IllegalArgumentException("The tag for custom_online_check_in_group_toolbar is invalid. Received: " + tag);
                                case 80:
                                    if ("layout/custom_online_check_in_guide_0".equals(tag)) {
                                        return new C1992e2(eVar, viewArr);
                                    }
                                    throw new IllegalArgumentException("The tag for custom_online_check_in_guide is invalid. Received: " + tag);
                                default:
                                    switch (i2) {
                                        case 82:
                                            if ("layout/custom_online_check_in_image_room_number_0".equals(tag)) {
                                                return new C2028i2(eVar, viewArr);
                                            }
                                            throw new IllegalArgumentException("The tag for custom_online_check_in_image_room_number is invalid. Received: " + tag);
                                        case 83:
                                            if ("layout/custom_online_check_in_information_list_0".equals(tag)) {
                                                return new C2046k2(eVar, viewArr);
                                            }
                                            throw new IllegalArgumentException("The tag for custom_online_check_in_information_list is invalid. Received: " + tag);
                                        case 84:
                                            if ("layout/custom_operating_hours_0".equals(tag)) {
                                                return new C2064m2(eVar, viewArr);
                                            }
                                            throw new IllegalArgumentException("The tag for custom_operating_hours is invalid. Received: " + tag);
                                        case 85:
                                            if ("layout/custom_order_content_confirmation_cd_0".equals(tag)) {
                                                return new C2082o2(eVar, viewArr);
                                            }
                                            throw new IllegalArgumentException("The tag for custom_order_content_confirmation_cd is invalid. Received: " + tag);
                                        case 86:
                                            if ("layout/custom_order_content_confirmation_download_0".equals(tag)) {
                                                return new C2100q2(eVar, viewArr);
                                            }
                                            throw new IllegalArgumentException("The tag for custom_order_content_confirmation_download is invalid. Received: " + tag);
                                        case 87:
                                            if ("layout/custom_payment_options_0".equals(tag)) {
                                                return new C2117s2(eVar, viewArr);
                                            }
                                            throw new IllegalArgumentException("The tag for custom_payment_options is invalid. Received: " + tag);
                                        case 88:
                                            if ("layout/custom_photo_detail_0".equals(tag)) {
                                                return new C2135u2(eVar, viewArr);
                                            }
                                            throw new IllegalArgumentException("The tag for custom_photo_detail is invalid. Received: " + tag);
                                        case 89:
                                            if ("layout/custom_premier_access_confirm_use_time_and_ticket_view_0".equals(tag)) {
                                                return new C2153w2(eVar, viewArr);
                                            }
                                            throw new IllegalArgumentException("The tag for custom_premier_access_confirm_use_time_and_ticket_view is invalid. Received: " + tag);
                                        default:
                                            switch (i2) {
                                                case 106:
                                                    if ("layout/custom_service_detail_0".equals(tag)) {
                                                        return new C2011g3(eVar, viewArr);
                                                    }
                                                    throw new IllegalArgumentException("The tag for custom_service_detail is invalid. Received: " + tag);
                                                case 107:
                                                    if ("layout/custom_shop_detail_0".equals(tag)) {
                                                        return new C2029i3(eVar, viewArr);
                                                    }
                                                    throw new IllegalArgumentException("The tag for custom_shop_detail is invalid. Received: " + tag);
                                                case 108:
                                                    if ("layout/custom_show_place_seat_explanation_item_0".equals(tag)) {
                                                        return new C2047k3(eVar, viewArr);
                                                    }
                                                    throw new IllegalArgumentException("The tag for custom_show_place_seat_explanation_item is invalid. Received: " + tag);
                                                case 109:
                                                    if ("layout/custom_show_seat_explanation_item_0".equals(tag)) {
                                                        return new C2065m3(eVar, viewArr);
                                                    }
                                                    throw new IllegalArgumentException("The tag for custom_show_seat_explanation_item is invalid. Received: " + tag);
                                                default:
                                                    switch (i2) {
                                                        case 113:
                                                            if ("layout/custom_standby_pass_time_select_item_0".equals(tag)) {
                                                                return new C2136u3(eVar, viewArr);
                                                            }
                                                            throw new IllegalArgumentException("The tag for custom_standby_pass_time_select_item is invalid. Received: " + tag);
                                                        case 114:
                                                            if ("layout/custom_ticket_detail_0".equals(tag)) {
                                                                return new C2172y3(eVar, viewArr);
                                                            }
                                                            throw new IllegalArgumentException("The tag for custom_ticket_detail is invalid. Received: " + tag);
                                                        case 115:
                                                            if ("layout/custom_ticket_detail_back_0".equals(tag)) {
                                                                return new C2154w3(eVar, viewArr);
                                                            }
                                                            throw new IllegalArgumentException("The tag for custom_ticket_detail_back is invalid. Received: " + tag);
                                                        case 116:
                                                            if ("layout/custom_ticket_detail_list_0".equals(tag)) {
                                                                return new A3(eVar, viewArr);
                                                            }
                                                            throw new IllegalArgumentException("The tag for custom_ticket_detail_list is invalid. Received: " + tag);
                                                        case 117:
                                                            if ("layout/custom_ticket_detail_notice_0".equals(tag)) {
                                                                return new C3(eVar, viewArr);
                                                            }
                                                            throw new IllegalArgumentException("The tag for custom_ticket_detail_notice is invalid. Received: " + tag);
                                                        case 118:
                                                            if ("layout/custom_ticket_pager_0".equals(tag)) {
                                                                return new E3(eVar, viewArr);
                                                            }
                                                            throw new IllegalArgumentException("The tag for custom_ticket_pager is invalid. Received: " + tag);
                                                        case 119:
                                                            if ("layout/custom_time_layout_0".equals(tag)) {
                                                                return new G3(eVar, viewArr);
                                                            }
                                                            throw new IllegalArgumentException("The tag for custom_time_layout is invalid. Received: " + tag);
                                                    }
                                            }
                                    }
                            }
                    }
            }
        }
        return null;
    }
}
