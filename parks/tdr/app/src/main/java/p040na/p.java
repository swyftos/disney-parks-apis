package p040na;

import D8.User;
import jp.tokyodisneyresort.portalapp.flux.stores.RecommendFoodsDetailScreenStore;
import jp.tokyodisneyresort.portalapp.ui.recommendfoodsdetail.RecommendFoodsDetailActivity;
import p066w8.d;
import p066w8.q;
import p070x8.C1842u3;
import p070x8.o4;

/* JADX INFO: compiled from: RecommendFoodsDetailActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class p {
    public static void a(RecommendFoodsDetailActivity recommendFoodsDetailActivity, C1842u3 c1842u3) {
        recommendFoodsDetailActivity.actionCreator = c1842u3;
    }

    public static void b(RecommendFoodsDetailActivity recommendFoodsDetailActivity, d dVar) {
        recommendFoodsDetailActivity.dispatcher = dVar;
    }

    public static void c(RecommendFoodsDetailActivity recommendFoodsDetailActivity, RecommendFoodsDetailScreenStore recommendFoodsDetailScreenStore) {
        recommendFoodsDetailActivity.store = recommendFoodsDetailScreenStore;
    }

    public static void d(RecommendFoodsDetailActivity recommendFoodsDetailActivity, o4 o4Var) {
        recommendFoodsDetailActivity.userActionCreator = o4Var;
    }

    public static void e(RecommendFoodsDetailActivity recommendFoodsDetailActivity, q<User> qVar) {
        recommendFoodsDetailActivity.userAsyncDispatcher = qVar;
    }
}
