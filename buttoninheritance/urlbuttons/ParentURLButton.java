package buttoninheritance.urlbuttons;

import buttoninheritance.BrowserOpener;
import buttoninheritance.ButtonUI;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ParentURLButton extends ButtonUI implements ActionListener {
    protected String url;

    public ParentURLButton(String text, String url) {
        super(text);
        this.url = url;
        addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        BrowserOpener.openURL(url);
    }

    protected void renameButton(String name){
        this.setText(name);
    }

    
}
