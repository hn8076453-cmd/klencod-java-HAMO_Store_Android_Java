package com.hamostore.app;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.InputType;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class MainActivity extends Activity {
    private static final String WHATSAPP_NUMBER = "201000000000"; // استبدله برقم واتساب المتجر مع مفتاح الدولة
    private static final int BG = Color.rgb(9, 9, 9);
    private static final int PANEL = Color.rgb(24, 24, 24);
    private static final int RED = Color.rgb(244, 55, 55);
    private static final int WHITE = Color.WHITE;
    private static final int MUTED = Color.rgb(180, 180, 180);

    private LinearLayout root, productList;
    private final List<Product> products = new ArrayList<>();
    private String activeCategory = "الكل";

    static class Product {
        String name, category, description;
        Product(String n, String c, String d) { name=n; category=c; description=d; }
    }

    @Override public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        seedProducts();
        buildScreen();
        renderProducts();
    }

    private void seedProducts() {
        products.add(new Product("60 UC", "شدات ببجي", "شحن 60 UC لحساب PUBG Mobile"));
        products.add(new Product("325 UC", "شدات ببجي", "شحن 325 UC لحساب PUBG Mobile"));
        products.add(new Product("660 UC", "شدات ببجي", "شحن 660 UC لحساب PUBG Mobile"));
        products.add(new Product("1800 UC", "شدات ببجي", "شحن 1800 UC لحساب PUBG Mobile"));
        products.add(new Product("Royal Pass", "الرويال باس", "شحن الرويال باس حسب الموسم المتاح"));
        products.add(new Product("Elite Pass", "الرويال باس", "استفسر عن الباقة المتاحة"));
        products.add(new Product("حزم وعروض ببجي", "العروض والحزم", "حزم وعروض متنوعة حسب التوفر"));
        products.add(new Product("شحن خدمات أخرى", "خدمات أخرى", "اطلب الخدمة التي تحتاجها"));
    }

    private void buildScreen() {
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(BG);
        root.setPadding(dp(18), dp(16), dp(18), dp(8));
        setContentView(root);

        TextView brand = text("HAMO STORE", 27, RED, true);
        brand.setGravity(Gravity.CENTER);
        root.addView(brand, matchWrap());

        TextView subtitle = text("متجرك لشحن PUBG Mobile", 14, MUTED, false);
        subtitle.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams subP = matchWrap(); subP.bottomMargin=dp(18);
        root.addView(subtitle, subP);

        LinearLayout banner = panel();
        banner.setOrientation(LinearLayout.VERTICAL);
        banner.setPadding(dp(16), dp(16), dp(16), dp(16));
        TextView welcome = text("أهلاً بك في HAMO Store", 20, WHITE, true);
        banner.addView(welcome);
        TextView info = text("اختر الخدمة المناسبة، ثم أرسل طلبك إلى المتجر عبر واتساب.", 14, MUTED, false);
        LinearLayout.LayoutParams ip=matchWrap(); ip.topMargin=dp(7); banner.addView(info, ip);
        LinearLayout.LayoutParams bp=matchWrap(); bp.bottomMargin=dp(16); root.addView(banner,bp);

        TextView catTitle = text("الأقسام", 18, WHITE, true);
        LinearLayout.LayoutParams cp=matchWrap(); cp.bottomMargin=dp(8); root.addView(catTitle,cp);

        ScrollView catScroll = new ScrollView(this);
        catScroll.setHorizontalScrollBarEnabled(false);
        LinearLayout cats = new LinearLayout(this);
        cats.setOrientation(LinearLayout.HORIZONTAL);
        String[] categories = {"الكل", "شدات ببجي", "الرويال باس", "العروض والحزم", "خدمات أخرى"};
        for (String c : categories) {
            Button b = button(c, c.equals(activeCategory));
            LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-2, dp(42));
            p.rightMargin=dp(8); cats.addView(b,p);
            b.setOnClickListener(v -> {
                activeCategory=c;
                for (int i=0;i<cats.getChildCount();i++) {
                    Button x=(Button)cats.getChildAt(i);
                    styleButton(x, x.getText().toString().equals(activeCategory));
                }
                renderProducts();
            });
        }
        catScroll.addView(cats);
        LinearLayout.LayoutParams csp=matchWrap(); csp.bottomMargin=dp(14); root.addView(catScroll,csp);

        TextView productTitle = text("الخدمات المتاحة", 18, WHITE, true);
        LinearLayout.LayoutParams pt=matchWrap(); pt.bottomMargin=dp(8); root.addView(productTitle,pt);

        ScrollView scroll = new ScrollView(this);
        productList = new LinearLayout(this);
        productList.setOrientation(LinearLayout.VERTICAL);
        scroll.addView(productList);
        root.addView(scroll, new LinearLayout.LayoutParams(-1,0,1));

        TextView footer = text("الأسعار والتوفر يتم تأكيدهما عند الطلب", 12, MUTED, false);
        footer.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams fp=matchWrap(); fp.topMargin=dp(8); root.addView(footer,fp);
    }

    private void renderProducts() {
        productList.removeAllViews();
        int count=0;
        for (Product p : products) {
            if (!activeCategory.equals("الكل") && !p.category.equals(activeCategory)) continue;
            count++;
            LinearLayout card=panel();
            card.setOrientation(LinearLayout.VERTICAL);
            card.setPadding(dp(15),dp(13),dp(15),dp(13));
            TextView name=text(p.name,17,WHITE,true);
            card.addView(name);
            TextView desc=text(p.description,13,MUTED,false);
            LinearLayout.LayoutParams descP=matchWrap(); descP.topMargin=dp(5); card.addView(desc,descP);
            LinearLayout row=new LinearLayout(this);
            row.setGravity(Gravity.CENTER_VERTICAL);
            TextView price=text("السعر: تواصل معنا",13,RED,true);
            row.addView(price,new LinearLayout.LayoutParams(0,-2,1));
            Button order=button("اطلب الآن",true);
            row.addView(order,new LinearLayout.LayoutParams(-2,dp(42)));
            LinearLayout.LayoutParams rp=matchWrap(); rp.topMargin=dp(12); card.addView(row,rp);
            order.setOnClickListener(v -> showOrderDialog(p));
            LinearLayout.LayoutParams cardP=matchWrap(); cardP.bottomMargin=dp(10);
            productList.addView(card,cardP);
        }
        if(count==0) {
            TextView empty=text("لا توجد خدمات في هذا القسم حالياً.",14,MUTED,false);
            productList.addView(empty);
        }
    }

    private void showOrderDialog(Product product) {
        LinearLayout form=new LinearLayout(this);
        form.setOrientation(LinearLayout.VERTICAL);
        form.setPadding(dp(18),dp(8),dp(18),0);
        EditText player=new EditText(this);
        player.setSingleLine(true);
        player.setHint("Player ID");
        player.setTextColor(WHITE); player.setHintTextColor(MUTED);
        player.setInputType(InputType.TYPE_CLASS_TEXT);
        form.addView(player,matchWrap());

        EditText server=new EditText(this);
        server.setSingleLine(true);
        server.setHint("Server ID (إن وجد)");
        server.setTextColor(WHITE); server.setHintTextColor(MUTED);
        form.addView(server,matchWrap());

        EditText notes=new EditText(this);
        notes.setHint("ملاحظات إضافية (اختياري)");
        notes.setTextColor(WHITE); notes.setHintTextColor(MUTED);
        form.addView(notes,matchWrap());

        AlertDialog dialog=new AlertDialog.Builder(this)
            .setTitle("طلب: "+product.name)
            .setView(form)
            .setNegativeButton("إلغاء",null)
            .setPositiveButton("إرسال الطلب",null)
            .create();
        dialog.setOnShowListener(x -> dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            String id=player.getText().toString().trim();
            if(id.isEmpty()) {
                player.setError("أدخل Player ID");
                return;
            }
            String message="طلب جديد من HAMO Store\\n"
                +"الخدمة: "+product.name+"\\n"
                +"Player ID: "+id+"\\n"
                +"Server ID: "+server.getText().toString().trim()+"\\n"
                +"ملاحظات: "+notes.getText().toString().trim();
            openWhatsApp(message);
            dialog.dismiss();
        }));
        dialog.show();
    }

    private void openWhatsApp(String message) {
        try {
            String encoded=java.net.URLEncoder.encode(message, "UTF-8");
            String url="https://wa.me/"+WHATSAPP_NUMBER+"?text="+encoded;
            Intent i=new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            startActivity(i);
        } catch(Exception e) {
            Toast.makeText(this,"تعذر فتح واتساب. تحقق من تثبيته ورقم المتجر.",Toast.LENGTH_LONG).show();
        }
    }

    private LinearLayout panel() {
        LinearLayout l=new LinearLayout(this);
        l.setBackground(bg(PANEL,16,Color.rgb(55,55,55)));
        return l;
    }
    private TextView text(String s,int size,int color,boolean bold) {
        TextView t=new TextView(this); t.setText(s); t.setTextSize(size); t.setTextColor(color);
        if(bold)t.setTypeface(Typeface.DEFAULT,Typeface.BOLD);
        return t;
    }
    private Button button(String s,boolean selected) {
        Button b=new Button(this); b.setText(s); b.setTextSize(12); b.setAllCaps(false);
        styleButton(b,selected); return b;
    }
    private void styleButton(Button b,boolean selected) {
        b.setTextColor(WHITE);
        b.setBackground(bg(selected?RED:PANEL,12,selected?RED:Color.rgb(75,75,75)));
    }
    private GradientDrawable bg(int color,int radius,int stroke) {
        GradientDrawable d=new GradientDrawable(); d.setColor(color); d.setCornerRadius(dp(radius));
        d.setStroke(dp(1),stroke); return d;
    }
    private LinearLayout.LayoutParams matchWrap(){return new LinearLayout.LayoutParams(-1,-2);}
    private int dp(int v){return (int)(v*getResources().getDisplayMetrics().density+0.5f);}
}