import repository.ContactRepository;
import service.ContactService;
import state.ContactState;
import view.ContactView;

import java.util.Scanner;

public class ContactMain {
    public static void main(String[] args) {
        //  처음 생성할때 스캐너를 갖고 시작하도록 스캐너를
        //  생성자 주입방식으로 넣고 시작
        Scanner sc = new Scanner(System.in);
        ContactState state = new ContactState();
        ContactRepository contactRepository = new ContactRepository(state);
        ContactService contactService = new ContactService(state, contactRepository);
        ContactView contactView = new ContactView(sc, contactService);
        //  화면 호출
        contactView.run();
    }
}