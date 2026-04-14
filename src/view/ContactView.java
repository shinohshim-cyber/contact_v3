package view;

import service.ContactService;
import vo.Contact;

import java.util.*;

public class ContactView {
    private final  Scanner sc;
    private final ContactService service = new ContactService();

    public ContactView(Scanner sc) {
        this.sc = sc;
    }

    public void run(){
        while(true){
            System.out.println("1. 추가 2. 목록 3. 수정 4. 삭제 5. 이름의 일부로 검색 -1:종료");
            int cmd = sc.nextInt();
            switch (cmd){
                case -1:
                    return;
                case 1:
                    create();
                    break;
                case 2:
                    readAll();
                    break;
                case 3:
                    update();
                    break;
                case 4:
                    delete();
                    break;
                case 5:
                    search();
                    break;
                default:
                    System.out.println("잘 못 입력함.");
            }
        }
    }

    private void search(){
        System.out.println("검색할 이름의 일부를 입력하세요.");
        String name = sc.next();
        Map<Integer, Contact> searchList = service.search(name);
        if(searchList.size() == 0){
            System.out.println("검색 결과 없습니다.");
        }
        else{
            for(Integer key : searchList.keySet()){
                Contact contact = searchList.get(key);
                System.out.println(contact);
            }
        }
    }

    private void create(){
        System.out.println("이름 입력하세요.");
        String name = sc.next();
        System.out.println("전화번호를 입력하세요");
        String phone = sc.next();
        service.create(name, phone);
    }

    private void readAll(){
        Map<Integer, Contact> list = service.findAll();
        if(list.size() == 0) {
            System.out.println("목록이 없습니다.");
            return;
        }
        for(Integer key : list.keySet()){
            Contact contact = list.get(key);
            System.out.println(contact);
        }
    }

    private void update(){
        Map<Integer, Contact> list = service.findAll();
        if(list.size() == 0) {
            System.out.println("리스트가 비어있어요.");
            System.out.println("메뉴로 이동합니다.");
        }else {
            for(Integer key : list.keySet()){
                Contact contact = list.get(key);
                System.out.println(contact);
            }
            System.out.println("수정할 id를 입력하세요.");
            int id = sc.nextInt();
            Optional<Contact> contact = service.findById(id);
            if(contact.isPresent()){
                Contact afterContact = contact.get();
                System.out.println(afterContact.getName() + " 수정할 이름 입력하세요.");
                String name = sc.next();
                System.out.println(afterContact.getPhone() + " 수정할 전화번호를 입력하세요");
                String phone = sc.next();
                afterContact.setName(name);
                afterContact.setPhone(phone);
                service.update(id, afterContact);
            }else{
                System.out.println("수정할 id를 입력하세요.");
            }
        }
    }

    private void delete(){
        Map<Integer, Contact> list = service.findAll();
        if(list.size() == 0) {
            System.out.println("리스트가 비어있어요.");
            System.out.println("메뉴로 이동합니다.");
        }else {
            for(Integer key : list.keySet()){
                Contact contact = list.get(key);
                System.out.println(contact);
            }
            System.out.println("삭제할 id를 입력하세요.");
            int id = sc.nextInt();
            service.delete(id);
        }
    }
}

