package com.omarea.vtools.activities;

import android.view.View;
/* loaded from: /tmp/jadx-10340276197810293799.dex */
public final class ActivityPowerStat extends a.p5 {
    public static final /* synthetic */ a.gu0[] D;
    public int A;
    public final a.mr B;
    public final a.gy C;
    public final a.yq1 d = a.b20.i(this, 2131362044);
    public final a.yq1 e = a.b20.i(this, 2131362054);
    public final a.yq1 f = a.b20.i(this, 2131362069);
    public final a.yq1 g = a.b20.i(this, 2131362071);
    public final a.yq1 h = a.b20.i(this, 2131362072);
    public final a.yq1 i = a.b20.i(this, 2131362073);
    public final a.yq1 j = a.b20.i(this, 2131362077);
    public final a.yq1 k = a.b20.i(this, 2131362133);
    public final a.yq1 l = a.b20.i(this, 2131362457);
    public final a.yq1 m = a.b20.i(this, 2131362851);
    public final a.yq1 n = a.b20.i(this, 2131362906);
    public final a.yq1 o = a.b20.i(this, 2131362986);
    public final a.yq1 p = a.b20.i(this, 2131363035);
    public final a.yq1 q = a.b20.i(this, 2131363158);
    public final a.yq1 r = a.b20.i(this, 2131362598);
    public final a.yq1 s = a.b20.i(this, 2131363351);
    public final a.yq1 t = a.b20.i(this, 2131363354);
    public final a.yq1 u = a.b20.i(this, 2131363355);
    public final a.yq1 v = a.b20.i(this, 2131363365);
    public final a.yq1 w = a.b20.i(this, 2131361914);
    public final a.yq1 x = a.b20.i(this, 2131361921);
    public final a.au y;
    public final int z;

    static {
        a.d81 d81Var = new a.d81(com.omarea.vtools.activities.ActivityPowerStat.class, "avg_power", "getAvg_power()Landroid/widget/TextView;");
        a.na1.f375a.getClass();
        D = new a.gu0[]{d81Var, new a.d81(com.omarea.vtools.activities.ActivityPowerStat.class, "battery_capacity", "getBattery_capacity()Landroid/widget/TextView;"), new a.d81(com.omarea.vtools.activities.ActivityPowerStat.class, "battery_size", "getBattery_size()Landroid/widget/TextView;"), new a.d81(com.omarea.vtools.activities.ActivityPowerStat.class, "battery_stats", "getBattery_stats()Landroidx/recyclerview/widget/RecyclerView;"), new a.d81(com.omarea.vtools.activities.ActivityPowerStat.class, "battery_status", "getBattery_status()Landroid/widget/TextView;"), new a.d81(com.omarea.vtools.activities.ActivityPowerStat.class, "battery_temperature", "getBattery_temperature()Landroid/widget/TextView;"), new a.d81(com.omarea.vtools.activities.ActivityPowerStat.class, "battery_voltage", "getBattery_voltage()Landroid/widget/TextView;"), new a.d81(com.omarea.vtools.activities.ActivityPowerStat.class, "charge_controller", "getCharge_controller()Landroid/widget/TextView;"), new a.d81(com.omarea.vtools.activities.ActivityPowerStat.class, "electricity_adj_unit", "getElectricity_adj_unit()Landroid/widget/TextView;"), new a.d81(com.omarea.vtools.activities.ActivityPowerStat.class, "more_charge", "getMore_charge()Landroid/widget/TextView;"), new a.d81(com.omarea.vtools.activities.ActivityPowerStat.class, "nav_scene_service_not_active", "getNav_scene_service_not_active()Landroid/view/View;"), new a.d81(com.omarea.vtools.activities.ActivityPowerStat.class, "predict_time", "getPredict_time()Landroid/widget/TextView;"), new a.d81(com.omarea.vtools.activities.ActivityPowerStat.class, "screen_on_duration", "getScreen_on_duration()Landroid/widget/TextView;"), new a.d81(com.omarea.vtools.activities.ActivityPowerStat.class, "sort_by_time", "getSort_by_time()Landroid/widget/ImageView;"), new a.d81(com.omarea.vtools.activities.ActivityPowerStat.class, "group_by_type", "getGroup_by_type()Landroid/widget/ImageView;"), new a.d81(com.omarea.vtools.activities.ActivityPowerStat.class, "view_realtime_values", "getView_realtime_values()Landroid/widget/LinearLayout;"), new a.d81(com.omarea.vtools.activities.ActivityPowerStat.class, "view_time", "getView_time()Lcom/omarea/ui/power/PowerStatView;"), new a.d81(com.omarea.vtools.activities.ActivityPowerStat.class, "view_time_title", "getView_time_title()Landroid/widget/TextView;"), new a.d81(com.omarea.vtools.activities.ActivityPowerStat.class, "watt_mode", "getWatt_mode()Landroid/widget/ImageView;"), new a.d81(com.omarea.vtools.activities.ActivityPowerStat.class, "action_delete", "getAction_delete()Landroid/widget/ImageButton;"), new a.d81(com.omarea.vtools.activities.ActivityPowerStat.class, "action_history", "getAction_history()Landroid/widget/ImageButton;")};
    }

    /* JADX WARN: Type inference failed for: r0v45, types: [a.gy, java.lang.Object] */
    public ActivityPowerStat() {
        a.au f = a.au.f();
        this.y = f;
        int h = f.h();
        this.z = h;
        this.A = h;
        this.B = new a.mr();
        this.C = new a.gy();
    }

    public final android.widget.TextView o() {
        return (android.widget.TextView) this.e.a(D[1]);
    }

    @Override // a.p5, a.kk0, androidx.activity.ComponentActivity, a.nw, android.app.Activity
    public final void onCreate(android.os.Bundle bundle) {
        super.onCreate(bundle);
        setContentView(2131558466);
        setBackArrow();
        a.gu0[] gu0VarArr = D;
        int i = 8;
        ((android.widget.TextView) this.l.a(gu0VarArr[8])).setOnClickListener(new a.qd(this, 0));
        int i2 = 9;
        ((android.widget.TextView) this.m.a(gu0VarArr[9])).setOnClickListener(new a.qd(this, 1));
        a.u20 u20Var = a.z80.f728a;
        a.wv.M0(a.wv.b(a.by0.f57a), null, new a.sd(this, null), 3);
        androidx.recyclerview.widget.RecyclerView p = p();
        androidx.recyclerview.widget.LinearLayoutManager linearLayoutManager = new androidx.recyclerview.widget.LinearLayoutManager(1);
        linearLayoutManager.n1(1);
        linearLayoutManager.y = false;
        p.setLayoutManager(linearLayoutManager);
        ((android.widget.TextView) this.u.a(gu0VarArr[17])).setOnClickListener(new a.qd(this, 2));
        q().setOnClickListener(new a.qd(this, 3));
        com.omarea.ui.power.PowerStatView q = q();
        a.cp cpVar = com.omarea.Scene.c;
        q.setShowIcons(a.fs1.s("power_show_icons", true));
        a.gu0 gu0Var = gu0VarArr[13];
        a.yq1 yq1Var = this.q;
        ((android.widget.ImageView) yq1Var.a(gu0Var)).setAlpha(a.fs1.s("pu_sort_with_sum", true) ? 1.0f : 0.3f);
        a.gu0 gu0Var2 = gu0VarArr[14];
        a.yq1 yq1Var2 = this.r;
        ((android.widget.ImageView) yq1Var2.a(gu0Var2)).setAlpha(a.fs1.s("pu_group_mode", false) ? 1.0f : 0.3f);
        ((android.widget.ImageView) yq1Var.a(gu0VarArr[13])).setOnClickListener(new a.qd(this, 4));
        a.gu0 gu0Var3 = gu0VarArr[18];
        a.yq1 yq1Var3 = this.v;
        ((android.widget.ImageView) yq1Var3.a(gu0Var3)).setAlpha(a.fs1.s("pu_watt_mode", true) ? 0.3f : 1.0f);
        ((android.widget.ImageView) yq1Var3.a(gu0VarArr[18])).setOnClickListener(new a.qd(this, 5));
        ((android.widget.ImageView) yq1Var2.a(gu0VarArr[14])).setOnClickListener(new a.qd(this, 6));
        this.n.a(gu0VarArr[10]).setOnClickListener(new a.qd(this, 7));
        ((android.widget.ImageButton) this.w.a(gu0VarArr[19])).setOnClickListener(new a.qd(this, i));
        ((android.widget.ImageButton) this.x.a(gu0VarArr[20])).setOnClickListener(new a.qd(this, i2));
    }

    @Override // a.p5, a.kk0, android.app.Activity
    public final void onResume() {
        super.onResume();
        setTitle(getString(2131952918));
        try {
            r();
        } catch (java.lang.Throwable th) {
            a.au auVar = this.y;
            if (auVar != null) {
                auVar.d = null;
                try {
                    auVar.m();
                } catch (java.lang.Throwable th2) {
                    return;
                }
            }
            try {
                r();
            } catch (java.lang.Throwable th3) {
            }
        }
    }

    public final androidx.recyclerview.widget.RecyclerView p() {
        return (androidx.recyclerview.widget.RecyclerView) this.g.a(D[3]);
    }

    public final com.omarea.ui.power.PowerStatView q() {
        return (com.omarea.ui.power.PowerStatView) this.t.a(D[16]);
    }

    /**
     * Load battery usage statistics for the selected session and update the UI.
     *
     * <p>Restored from Alpha14 Lite and fixed to measure actual screen-on sampling duration
     * ({@code count(1) * 3s}) instead of {@code max(time) - min(time)}, and to compute lock-screen
     * duration as {@code total_span - screen_on_duration} because sampling pauses while screen off.
     */
    public final void r() {
        final int capacity = a.oq0.f;
        final double temperature = a.oq0.f417a;
        final float rawCapacity = this.B.d(capacity);
        final double voltage = a.oq0.f();
        final java.lang.String sessionStr = a.ii1.d("", this.A);

        this.y.m();
        final java.util.ArrayList<com.omarea.model.PowerStatAVG> data = new java.util.ArrayList<>();
        java.lang.String listSql =
                "select * from ("
                        + "select avg(current) AS current, avg(current * voltage) AS power, avg(temperature) as avg, min(temperature) as min, max(temperature) as max, package, mode, count(current) "
                        + "from records where session = ?1 and status in (?2, ?3) and screen_on = 1 "
                        + "and package is not null and package != '' and package not like '%:%' and package not like '% %' and package not like '%#%' and package not like 'Notification%' "
                        + "and package not in ('android','com.android.systemui','com.oplus.screenshot','com.omarea.vtools') "
                        + "group by package, mode "
                        + "union all "
                        + "select avg(current) AS current, avg(current * voltage) AS power, avg(temperature) as avg, min(temperature) as min, max(temperature) as max, '锁屏' as package, '' as mode, "
                        + "max(0, ((select max(cast(time as integer)) - min(cast(time as integer)) from records where session = ?4 and status in (?5, ?6)) / 3000) "
                        + "- (select count(1) from records where session = ?4 and status in (?5, ?6) and screen_on = 1)) "
                        + "from records where session = ?4 and status in (?5, ?6) and screen_on = 0 having count(1) > 0"
                        + ") r order by current";
        try (android.database.Cursor cursor = ((android.database.sqlite.SQLiteDatabase) this.y.d).rawQuery(
                listSql, new java.lang.String[]{sessionStr, "3", "4", sessionStr, "3", "4"})) {
            while (cursor.moveToNext()) {
                com.omarea.model.PowerStatAVG item = new com.omarea.model.PowerStatAVG();
                item.current = cursor.getInt(0);
                item.power = cursor.getDouble(1);
                item.avgTemperature = cursor.getInt(2);
                item.minTemperature = cursor.getInt(3);
                item.maxTemperature = cursor.getInt(4);
                item.packageName = cursor.getString(5);
                item.mode = cursor.getString(6);
                item.count = cursor.getInt(7);
                data.add(item);
            }
        } catch (java.lang.Exception unused) {
            data.clear();
        }

        a.rx0 rx0Var = new a.rx0(this, true, 4);
        a.wv.M0(a.wv.b(a.z80.b), null, new a.vd(data, rx0Var, this, null), 3);

        this.y.m();
        int screenOnCount = 0;
        try (android.database.Cursor cursor = ((android.database.sqlite.SQLiteDatabase) this.y.d).rawQuery(
                "select count(1) from records where session = ? and screen_on = 1 and status in (?, ?)",
                new java.lang.String[]{sessionStr, "3", "4"})) {
            if (cursor.moveToNext()) {
                screenOnCount = cursor.getInt(0);
            }
        }
        this.C.getClass();
        final java.lang.String totalDuration = a.gy.o((screenOnCount * 3L) / 60.0d);

        double rawPower = 0.0d;
        try (android.database.Cursor cursor = this.y.getWritableDatabase().rawQuery(
                "select avg(current * voltage) AS power from records where session = ? and status in (?, ?) and screen_on = 1",
                new java.lang.String[]{sessionStr, "3", "4"})) {
            if (cursor.moveToNext()) {
                rawPower = cursor.getDouble(0);
            }
        }
        final double avgPowerAbs = java.lang.Math.abs(rawPower);

        q().setSessionId(this.A);

        android.content.Context context = getContext();
        a.wv.w(context, "context");
        java.lang.Object systemService = context.getSystemService("accessibility");
        a.wv.t(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        boolean accessibilityActive = false;
        for (android.accessibilityservice.AccessibilityServiceInfo serviceInfo : ((android.view.accessibility.AccessibilityManager) systemService).getEnabledAccessibilityServiceList(-1)) {
            java.lang.String id = serviceInfo.getId();
            a.wv.v(id, "serviceInfo.id");
            if (a.yi1.h2(id, "AccessibilitySceneMode", false)) {
                accessibilityActive = true;
                break;
            }
        }
        final boolean isAccessibilityActive = accessibilityActive;

        final boolean realtime = this.z == this.A;
        java.lang.String resolvedTitle;
        if (realtime) {
            resolvedTitle = getString(2131952918);
        } else {
            a.l61 session = this.y.j(this.A);
            if (session != null) {
                resolvedTitle = a.gy.g(session.beginTime);
            } else {
                resolvedTitle = getString(2131952892);
                a.wv.v(resolvedTitle, "getString(R.string.menu_charge)");
            }
        }
        final java.lang.String title = resolvedTitle;

        a.cp cpVar = com.omarea.Scene.c;
        a.fs1.L(new java.lang.Runnable() {
            @Override
            public void run() {
                ActivityPowerStat.this.setTitle(title);

                View navWarning = ActivityPowerStat.this.n.a(D[10]);
                boolean hideWarning = isAccessibilityActive
                        || (a.fs1.D().getBoolean("daemon_auto", true) && a.wv.e(a.q10.t(), "root"));
                navWarning.setVisibility(hideWarning ? View.GONE : View.VISIBLE);

                android.widget.LinearLayout realtimeLayout = (android.widget.LinearLayout) ActivityPowerStat.this.s.a(D[15]);
                realtimeLayout.setVisibility(realtime ? View.VISIBLE : View.GONE);
                ActivityPowerStat.this.o().setVisibility(realtimeLayout.getVisibility());

                a.wh adapter = new a.wh(ActivityPowerStat.this.getContext(), data);
                boolean sortWithSum = a.fs1.s("pu_sort_with_sum", true);
                if (adapter.h != sortWithSum) {
                    adapter.h = sortWithSum;
                    adapter.s();
                    adapter.f();
                }
                boolean wattMode = a.fs1.s("pu_watt_mode", true);
                if (adapter.i != wattMode) {
                    adapter.i = wattMode;
                    adapter.s();
                    adapter.f();
                }
                boolean groupMode = a.fs1.s("pu_group_mode", false);
                if (adapter.j != groupMode) {
                    adapter.j = groupMode;
                    adapter.s();
                    adapter.f();
                }
                ActivityPowerStat.this.p().setAdapter(adapter);

                ((android.widget.TextView) ActivityPowerStat.this.p.a(D[12])).setText(totalDuration);

                android.widget.TextView avgPowerView = (android.widget.TextView) ActivityPowerStat.this.d.a(D[0]);
                android.widget.TextView predictView = (android.widget.TextView) ActivityPowerStat.this.o.a(D[11]);
                if (avgPowerAbs > 0.0d) {
                    a.ai1.v(new java.lang.Object[]{java.lang.Double.valueOf(avgPowerAbs / 1000.0d)}, 1, "%.2fW", "format(format, *args)", avgPowerView);
                    ActivityPowerStat.this.C.getClass();
                    predictView.setText(a.gy.o((a.oq0.d() / avgPowerAbs) * 60.0d * 0.9d));
                } else {
                    avgPowerView.setText("--W");
                    predictView.setText("--");
                }

                if (rawCapacity > -1.0f) {
                    java.lang.String capStr = rawCapacity + "%";
                    android.text.SpannableString spannable = new android.text.SpannableString(capStr);
                    if (a.yi1.g2(capStr, ".")) {
                        android.widget.TextView capView = ActivityPowerStat.this.o();
                        spannable.setSpan(
                                new android.text.style.AbsoluteSizeSpan((int) (capView.getTextSize() * 0.45d), false),
                                a.yi1.m2(capStr, ".", 0, false, 6),
                                a.yi1.q2(capStr, "%", 6),
                                33);
                        spannable.setSpan(
                                new android.text.style.AbsoluteSizeSpan((int) (capView.getTextSize() * 0.65d), false),
                                a.yi1.m2(capStr, "%", 0, false, 6),
                                capStr.length(),
                                33);
                    }
                    ActivityPowerStat.this.o().setText(spannable);
                } else {
                    ActivityPowerStat.this.o().setText(capacity + "%");
                }

                int statusResId;
                switch (a.oq0.i) {
                    case 2:
                        statusResId = 2131952043;
                        break;
                    case 3:
                        statusResId = 2131952044;
                        break;
                    case 4:
                        statusResId = 2131952046;
                        break;
                    case 5:
                        statusResId = 2131952045;
                        break;
                    default:
                        statusResId = 2131952048;
                        break;
                }
                ((android.widget.TextView) ActivityPowerStat.this.h.a(D[4])).setText(ActivityPowerStat.this.getString(statusResId));

                ((android.widget.TextView) ActivityPowerStat.this.j.a(D[6])).setText(voltage + "v");
                ((android.widget.TextView) ActivityPowerStat.this.i.a(D[5])).setText(temperature + "℃");

                android.widget.TextView sizeView = (android.widget.TextView) ActivityPowerStat.this.f.a(D[2]);
                if (a.fs1.s("pu_watt_mode", true)) {
                    java.lang.String whStr = java.lang.String.format("%.1f", java.lang.Double.valueOf(a.oq0.d() / 1000.0d));
                    a.wv.v(whStr, "format(format, *args)");
                    sizeView.setText(whStr.concat("Wh"));
                } else {
                    sizeView.setText(a.ai1.c(a.oq0.c(), "mAh   "));
                }
            }
        });
    }
}
